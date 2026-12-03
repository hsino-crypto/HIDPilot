package com.atharok.btremote.ui.views.remote

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.atharok.btremote.domain.entities.remoteInput.RemoteButtonProperties
import com.atharok.btremote.ui.components.DefaultElevatedCard
import com.atharok.btremote.ui.components.customButtons.RemoteIconRawButton
import com.atharok.btremote.ui.theme.surfaceElevationMedium

@Composable
fun MultimediaButtonsLayout(
    sendRemoteKeyReport: (ByteArray) -> Unit,
    modifier: Modifier = Modifier,
    shape: Shape = RectangleShape,
    elevation: Dp = surfaceElevationMedium()
) {
    DefaultElevatedCard(
        modifier = modifier,
        shape = shape,
        elevation = elevation
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Rewind
            RemoteIconRawButton(
                properties = RemoteButtonProperties.RewindButton,
                sendKeyReport = sendRemoteKeyReport,
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 6.dp, vertical = 4.dp),
                shape = shape,
                iconFillFraction = 0.62f
            )

            // Play / Pause
            RemoteIconRawButton(
                properties = RemoteButtonProperties.PlayPauseButton,
                sendKeyReport = sendRemoteKeyReport,
                modifier = Modifier
                    .weight(1.4f)
                    .padding(horizontal = 6.dp, vertical = 4.dp),
                shape = shape,
                iconFillFraction = 0.76f
            )

            // Forward
            RemoteIconRawButton(
                properties = RemoteButtonProperties.ForwardButton,
                sendKeyReport = sendRemoteKeyReport,
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 6.dp, vertical = 4.dp),
                shape = shape,
                iconFillFraction = 0.62f
            )
        }
    }
}
