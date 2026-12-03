package com.atharok.btremote.ui.views.remote

import com.atharok.btremote.ui.components.MaterialFilledTonalButton
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGesturesAfterLongPress
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.boundsInRoot
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.atharok.btremote.R
import com.atharok.btremote.common.utils.AppIcons
import com.atharok.btremote.common.utils.DEFAULT_VISIBLE_REMOTE_BUTTONS
import com.atharok.btremote.domain.entities.remoteInput.RemoteButtonProperties
import com.atharok.btremote.ui.components.TemplateDialog
import com.atharok.btremote.ui.components.TextLarge
import com.atharok.btremote.ui.components.TextNormal
import com.atharok.btremote.ui.components.TextNormalSecondary

private val CUSTOMIZABLE_REMOTE_BUTTONS =
    RemoteButtonProperties.entries.filter {
        !it.name.startsWith("Keyboard") &&
            it !in listOf(
                RemoteButtonProperties.MenuPickButton,
                RemoteButtonProperties.MenuUpButton,
                RemoteButtonProperties.MenuDownButton,
                RemoteButtonProperties.MenuLeftButton,
                RemoteButtonProperties.MenuRightButton
            )
    }

@Composable
fun CustomizeRemoteButtonsDialog(
    currentVisibleButtons: List<String>,
    onSave: (List<String>) -> Unit,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier
) {
    val selectedButtons = remember(currentVisibleButtons) {
        mutableStateListOf<String>().apply {
            val validButtons = currentVisibleButtons
                .filter { name ->
                    CUSTOMIZABLE_REMOTE_BUTTONS.any { it.name == name }
                }
                .distinct()

            if (validButtons.isNotEmpty()) {
                addAll(validButtons)
            } else {
                addAll(DEFAULT_VISIBLE_REMOTE_BUTTONS)
            }
        }
    }

    val rowBounds = remember {
        mutableStateMapOf<String, Rect>()
    }

    var draggingButtonName by remember {
        mutableStateOf<String?>(null)
    }

    var dragPointerY by remember {
        mutableStateOf(0f)
    }

    val availableButtons = CUSTOMIZABLE_REMOTE_BUTTONS.filter {
        it.name !in selectedButtons
    }

    val toggleButton: (String) -> Unit = { buttonName ->
        if (buttonName in selectedButtons) {
            if (selectedButtons.size > 1) {
                selectedButtons.remove(buttonName)
            }
        } else {
            selectedButtons.add(buttonName)
        }
    }

    TemplateDialog(
        title = {
            Column {
                TextLarge(
                    text = stringResource(R.string.customize_remote_buttons)
                )

                TextNormalSecondary(
                    text = stringResource(R.string.customize_remote_buttons_description),
                    modifier = Modifier.padding(
                        top = dimensionResource(R.dimen.padding_small)
                    )
                )

                TextNormalSecondary(
                    text = stringResource(R.string.reorder_remote_buttons_hint),
                    modifier = Modifier.padding(
                        top = dimensionResource(R.dimen.padding_small)
                    )
                )
            }
        },
        
        content = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(
                        max = LocalWindowInfo.current.containerDpSize.height * 0.6f
                    )
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                                MaterialFilledTonalButton(
                    onClick = {
                        selectedButtons.clear()
                        selectedButtons.addAll(DEFAULT_VISIBLE_REMOTE_BUTTONS)
                        rowBounds.clear()
                    },
                    modifier = Modifier.fillMaxWidth(),
                    text = stringResource(R.string.restore_default_buttons),
                    icon = AppIcons.Refresh
                )

                // ---- Selected Buttons ----

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            top = dimensionResource(R.dimen.padding_small),
                            bottom = dimensionResource(R.dimen.padding_small)
                        ),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    TextNormal(
                        text = stringResource(R.string.buttons_on_main_screen),
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.SemiBold
                    )

                    TextNormalSecondary(
                        text = selectedButtons.size.toString()
                    )
                }

                selectedButtons.toList().forEach { buttonName ->
                    val button = CUSTOMIZABLE_REMOTE_BUTTONS
                        .firstOrNull { it.name == buttonName }

                    if (button != null) {
                        key(button.name) {
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.primaryContainer
                                    .copy(alpha = 0.25f),
                                border = BorderStroke(
                                    1.dp,
                                    MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)
                                )
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .onGloballyPositioned {
                                            rowBounds[button.name] = it.boundsInRoot()
                                        }
                                        .clickable {
                                            toggleButton(button.name)
                                        }
                                        .padding(
                                            horizontal = 8.dp,
                                            vertical = 6.dp
                                        ),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Checkbox(
                                        checked = true,
                                        onCheckedChange = null,
                                        colors = CheckboxDefaults.colors(
                                            checkedColor = MaterialTheme.colorScheme.primary,
                                            checkmarkColor = MaterialTheme.colorScheme.onPrimary
                                        )
                                    )

                                    Icon(
                                        imageVector = button.icon,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(24.dp)
                                    )

                                    TextNormal(
                                        text = stringResource(button.stringRes),
                                        modifier = Modifier.weight(1f)
                                    )

                                    // Drag Handle
                                    Icon(
                                        imageVector = AppIcons.Gesture,
                                        contentDescription = stringResource(
                                            R.string.reorder_remote_buttons_hint
                                        ),
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier
                                            .size(28.dp)
                                            .padding(3.dp)
                                            .pointerInput(button.name) {
                                                detectDragGesturesAfterLongPress(
                                                    onDragStart = {
                                                        draggingButtonName = button.name
                                                        dragPointerY =
                                                            rowBounds[button.name]?.center?.y
                                                                ?: 0f
                                                    },
                                                    onDragEnd = {
                                                        draggingButtonName = null
                                                    },
                                                    onDragCancel = {
                                                        draggingButtonName = null
                                                    },
                                                    onDrag = { change, dragAmount ->
                                                        change.consume()
                                                        dragPointerY += dragAmount.y

                                                        val movingName = draggingButtonName

                                                        if (movingName != null) {
                                                            val targetName =
                                                                selectedButtons.firstOrNull { name ->
                                                                    val bounds = rowBounds[name]

                                                                    name != movingName &&
                                                                        bounds != null &&
                                                                        dragPointerY >= bounds.top &&
                                                                        dragPointerY <= bounds.bottom
                                                                }

                                                            if (targetName != null) {
                                                                val fromIndex =
                                                                    selectedButtons.indexOf(movingName)

                                                                val toIndex =
                                                                    selectedButtons.indexOf(targetName)

                                                                if (
                                                                    fromIndex >= 0 &&
                                                                    toIndex >= 0 &&
                                                                    fromIndex != toIndex
                                                                ) {
                                                                    selectedButtons.removeAt(fromIndex)
                                                                    selectedButtons.add(
                                                                        toIndex,
                                                                        movingName
                                                                    )
                                                                }
                                                            }
                                                        }
                                                    }
                                                )
                                            }
                                    )
                                }
                            }
                        }
                    }
                }

                // ---- Available Buttons ----

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            top = dimensionResource(R.dimen.padding_medium),
                            bottom = dimensionResource(R.dimen.padding_small)
                        ),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    TextNormal(
                        text = stringResource(R.string.available_remote_buttons),
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.SemiBold
                    )

                    TextNormalSecondary(
                        text = availableButtons.size.toString()
                    )
                }

                availableButtons.forEach { button ->
                    key(button.name) {
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            border = BorderStroke(
                                1.dp,
                                MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.35f)
                            )
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        toggleButton(button.name)
                                    }
                                    .padding(
                                        horizontal = 8.dp,
                                        vertical = 6.dp
                                    ),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Checkbox(
                                    checked = false,
                                    onCheckedChange = null,
                                    colors = CheckboxDefaults.colors(
                                        uncheckedColor = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                )

                                Icon(
                                    imageVector = button.icon,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(24.dp)
                                )

                                TextNormal(
                                    text = stringResource(button.stringRes),
                                    modifier = Modifier.weight(1f)
                                )

                                TextNormalSecondary(
                                    text = "+"
                                )
                            }
                        }
                    }
                }
            }
        },
        modifier = modifier,
        confirmButtonText = stringResource(android.R.string.ok),
        onConfirmation = {
            onSave(selectedButtons.toList())
            onDismissRequest()
        },
        dismissButtonText = stringResource(R.string.close),
        onDismissRequest = onDismissRequest
    )
}
