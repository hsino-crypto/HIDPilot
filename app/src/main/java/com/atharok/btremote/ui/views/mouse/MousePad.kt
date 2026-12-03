package com.atharok.btremote.ui.views.mouse

import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.input.pointer.PointerInputChange
import androidx.compose.ui.input.pointer.changedToDown
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.positionChange
import com.atharok.btremote.common.utils.AppIcons
import com.atharok.btremote.common.utils.Ref
import com.atharok.btremote.common.utils.TAP_DRIFT_MAX_PX
import com.atharok.btremote.common.utils.TAP_DURATION_MAX
import com.atharok.btremote.domain.entities.remoteInput.MouseAction
import com.atharok.btremote.ui.components.DefaultElevatedCard

@Composable
fun MousePad(
    mouseSpeed: Float,
    scrollSpeed: Float,
    sendMouseAction: (input: MouseAction) -> Unit,
    sendMousePosition: (Float, Float) -> Unit,
    sendMouseScroll: (Float) -> Unit,
    shape: Shape,
    modifier: Modifier = Modifier
) {
    val tapStartTimestamp = remember { Ref(0L) }
    val tapFingerCount = remember { Ref(0) }
    val tapAccumulatedDrift = remember { Ref(0f) }
    val scrollAccumulator = remember { Ref(0f) }

    val currentSendMouseAction = rememberUpdatedState(sendMouseAction)
    val currentSendMousePosition = rememberUpdatedState(sendMousePosition)
    val currentSendMouseScroll = rememberUpdatedState(sendMouseScroll)

    DefaultElevatedCard(
        modifier = modifier,
        shape = shape
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(mouseSpeed, scrollSpeed) {
                    awaitEachGesture {
                        val down = awaitFirstDown()

                        tapStartTimestamp.value = down.uptimeMillis
                        tapFingerCount.value = 1
                        tapAccumulatedDrift.value = 0f
                        scrollAccumulator.value = 0f

                        while (true) {
                            val event = awaitPointerEvent()
                            val inputChanges = event.changes

                            doMove(
                                mouseSpeed = mouseSpeed,
                                inputChanges = inputChanges,
                                sendMousePosition = currentSendMousePosition.value
                            )

                            doTap(
                                inputChanges = inputChanges,
                                tapStartTimestamp = tapStartTimestamp.value,
                                onTapStartTimestampChange = {
                                    tapStartTimestamp.value = it
                                },
                                tapFingerCount = tapFingerCount.value,
                                onTapFingerCountChange = {
                                    tapFingerCount.value = it
                                },
                                tapAccumulatedDrift = tapAccumulatedDrift.value,
                                onTapAccumulatedDriftChange = {
                                    tapAccumulatedDrift.value = it
                                },
                                sendMouseAction = currentSendMouseAction.value
                            )

                            doWheel(
                                inputChanges = inputChanges,
                                scrollSpeed = scrollSpeed,
                                scrollAccumulator = scrollAccumulator,
                                sendMouseScroll = currentSendMouseScroll.value
                            )

                            inputChanges.forEach { it.consume() }

                            if (inputChanges.none { it.pressed }) break
                        }
                    }
                }
        ) {
            Icon(
                imageVector = AppIcons.Mouse,
                contentDescription = null,
                modifier = Modifier
                    .align(Alignment.Center)
                    .fillMaxSize(0.16f),
                tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.13f)
            )
        }
    }
}

// ---- Actions ----

private fun doMove(
    mouseSpeed: Float,
    inputChanges: List<PointerInputChange>,
    sendMousePosition: (Float, Float) -> Unit
) {
    if (inputChanges.size != 1) return

    val delta: Offset = inputChanges.first().positionChange()

    sendMousePosition(
        delta.x * mouseSpeed,
        delta.y * mouseSpeed
    )
}

private fun doTap(
    inputChanges: List<PointerInputChange>,
    tapStartTimestamp: Long,
    onTapStartTimestampChange: (Long) -> Unit,
    tapFingerCount: Int,
    onTapFingerCountChange: (Int) -> Unit,
    tapAccumulatedDrift: Float,
    onTapAccumulatedDriftChange: (Float) -> Unit,
    sendMouseAction: (input: MouseAction) -> Unit
) {
    // Store the maximum number of fingers that simultaneously touched the pad.
    // 1 finger = left click, 2 fingers = right click, 3 fingers = middle click.
    if (inputChanges.size > tapFingerCount) {
        onTapFingerCountChange(inputChanges.size)
    }

    // Store the timestamp of the initial contact.
    val isFingerDown = inputChanges.any { it.changedToDown() }

    if (isFingerDown && tapStartTimestamp == 0L) {
        onTapStartTimestampChange(inputChanges.maxOf { it.uptimeMillis })
        return
    }

    // Track finger movement to distinguish taps from movement gestures.
    onTapAccumulatedDriftChange(
        tapAccumulatedDrift +
            inputChanges.maxOf { it.positionChange().getDistance() }
    )

    // Check whether all fingers have been lifted.
    val isAllFingersUp = inputChanges.none { it.pressed }

    if (isAllFingersUp) {
        val tapDuration =
            inputChanges.maxOf { it.uptimeMillis } - tapStartTimestamp

        if (
            tapDuration < TAP_DURATION_MAX &&
            tapAccumulatedDrift < TAP_DRIFT_MAX_PX
        ) {
            when (tapFingerCount) {
                1 -> sendMouseAction(MouseAction.MOUSE_CLICK_LEFT)
                2 -> sendMouseAction(MouseAction.MOUSE_CLICK_RIGHT)
                3 -> sendMouseAction(MouseAction.MOUSE_CLICK_MIDDLE)
            }

            sendMouseAction(MouseAction.NONE)
        }

        // Reset state.
        onTapStartTimestampChange(0L)
        onTapFingerCountChange(0)
        onTapAccumulatedDriftChange(0f)
    }
}

private fun doWheel(
    inputChanges: List<PointerInputChange>,
    scrollSpeed: Float,
    scrollAccumulator: Ref<Float>,
    sendMouseScroll: (Float) -> Unit
) {
    if (inputChanges.size != 2) return

    // Average the vertical movement across both fingers.
    val avgDeltaY = inputChanges
        .map { it.positionChange().y }
        .average()
        .toFloat()

    if (avgDeltaY == 0f) return

    // Accumulate movement until a full scroll step is reached.
    scrollAccumulator.value += avgDeltaY

    val steps = (scrollAccumulator.value / 20f).toInt()

    if (steps != 0) {
        sendMouseScroll(steps * scrollSpeed)
        sendMouseScroll(0f)

        scrollAccumulator.value -= steps * 20f
    }
}
