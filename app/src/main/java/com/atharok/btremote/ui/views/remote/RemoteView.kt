package com.atharok.btremote.ui.views.remote

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import com.atharok.btremote.common.utils.DEFAULT_VISIBLE_REMOTE_BUTTONS
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.atharok.btremote.R
import com.atharok.btremote.common.utils.AppIcons
import com.atharok.btremote.domain.entities.remoteInput.RemoteButtonProperties
import com.atharok.btremote.ui.components.customButtons.IconSurfaceButton
import com.atharok.btremote.ui.components.customButtons.RemoteIconSurfaceButton

@Composable
fun RemoteView(
    sendRemoteKeyReport: (ByteArray) -> Unit,
    sendKeyboardKeyReport: (ByteArray) -> Unit,
    modifier: Modifier = Modifier,
    buttonShape: Shape = RoundedCornerShape(16.dp),
    visibleRemoteButtons: List<String> = DEFAULT_VISIBLE_REMOTE_BUTTONS
) {
    val padding: Dp = dimensionResource(id = R.dimen.padding_normal)

    val buttonProperties = visibleRemoteButtons.mapNotNull { name ->
        RemoteButtonProperties.entries.firstOrNull { it.name == name }
    }.ifEmpty {
        DEFAULT_VISIBLE_REMOTE_BUTTONS.mapNotNull { name ->
            RemoteButtonProperties.entries.firstOrNull { it.name == name }
        }
    }

    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(padding),
        horizontalArrangement = Arrangement.spacedBy(padding),
        verticalArrangement = Arrangement.spacedBy(padding)
    ) {
        items(
            items = buttonProperties,
            key = { it.name }
        ) { properties ->

            RemoteIconSurfaceButton(
                properties = properties,
                sendKeyReport = sendRemoteKeyReport,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f),
                shape = buttonShape,
                iconFillFraction = when (properties) {
                    RemoteButtonProperties.PlayPauseButton -> 0.72f
                    RemoteButtonProperties.HomeButton -> 0.6f
                    else -> 0.55f
                },
                iconTint = if (properties == RemoteButtonProperties.PowerButton) {
                    MaterialTheme.colorScheme.error
                } else {
                    MaterialTheme.colorScheme.primary
                }
            )
        }
    }
}

@Composable
fun MinimalistRemoteView(
    sendRemoteKeyReport: (ByteArray) -> Unit,
    onTVChannelButtonsChanged: () -> Unit,
    onMoreButtonsVisibleChanged: () -> Unit,
    modifier: Modifier = Modifier,
    buttonShape: Shape = RoundedCornerShape(16.dp)
) {
    val padding: Dp = dimensionResource(id = R.dimen.padding_normal)

    Column(modifier = modifier) {
        MultimediaButtonsLayout(
            sendRemoteKeyReport = sendRemoteKeyReport,
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(padding),
            shape = buttonShape
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(2f),
            horizontalArrangement = Arrangement.Absolute.SpaceBetween
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .padding(padding),
                contentAlignment = Alignment.CenterStart
            ) {
                VerticalButtonsLayout(
                    topButtonProperties = RemoteButtonProperties.VolumeUpButton,
                    bottomButtonProperties = RemoteButtonProperties.VolumeDownButton,
                    sendRemoteKeyReport = sendRemoteKeyReport,
                    modifier = Modifier,
                    shape = buttonShape
                )
            }

            Column(
                modifier = Modifier.weight(2f)
            ) {
                Row(
                    modifier = Modifier.weight(1f)
                ) {
                    // Volume Mute
                    RemoteIconSurfaceButton(
                        properties = RemoteButtonProperties.VolumeMuteButton,
                        sendKeyReport = sendRemoteKeyReport,
                        modifier = Modifier
                            .weight(1f)
                            .padding(padding),
                        shape = buttonShape
                    )

                    // Closed Captions
                    RemoteIconSurfaceButton(
                        properties = RemoteButtonProperties.ClosedCaptionsButton,
                        sendKeyReport = sendRemoteKeyReport,
                        modifier = Modifier
                            .weight(1f)
                            .padding(padding),
                        shape = buttonShape,
                        iconFillFraction = 0.65f
                    )
                }

                Row(
                    modifier = Modifier.weight(1f)
                ) {
                    // TV Channel
                    IconSurfaceButton(
                        image = AppIcons.TVChannel,
                        contentDescription = stringResource(id = R.string.tv),
                        touchDown = {},
                        touchUp = onTVChannelButtonsChanged,
                        modifier = Modifier
                            .weight(1f)
                            .padding(padding),
                        shape = buttonShape
                    )

                    // More Buttons
                    IconSurfaceButton(
                        image = AppIcons.MoreHoriz,
                        contentDescription = stringResource(id = R.string.more_buttons),
                        touchDown = {},
                        touchUp = onMoreButtonsVisibleChanged,
                        modifier = Modifier
                            .weight(1f)
                            .padding(padding),
                        shape = buttonShape
                    )
                }
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .padding(padding),
                contentAlignment = Alignment.CenterEnd
            ) {
                VerticalButtonsLayout(
                    topButtonProperties = RemoteButtonProperties.BrightnessUpButton,
                    bottomButtonProperties = RemoteButtonProperties.BrightnessDownButton,
                    sendRemoteKeyReport = sendRemoteKeyReport,
                    modifier = Modifier,
                    shape = buttonShape
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Back
            RemoteIconSurfaceButton(
                properties = RemoteButtonProperties.BackButton,
                sendKeyReport = sendRemoteKeyReport,
                modifier = Modifier
                    .weight(1f)
                    .padding(padding),
                shape = buttonShape
            )

            // Home
            RemoteIconSurfaceButton(
                properties = RemoteButtonProperties.HomeButton,
                sendKeyReport = sendRemoteKeyReport,
                modifier = Modifier
                    .weight(1f)
                    .padding(padding),
                shape = buttonShape
            )

            // Menu
            RemoteIconSurfaceButton(
                properties = RemoteButtonProperties.MenuButton,
                sendKeyReport = sendRemoteKeyReport,
                modifier = Modifier
                    .weight(1f)
                    .padding(padding),
                shape = buttonShape,
                iconFillFraction = 0.65f
            )

            // Power
            RemoteIconSurfaceButton(
                properties = RemoteButtonProperties.PowerButton,
                sendKeyReport = sendRemoteKeyReport,
                modifier = Modifier
                    .weight(1f)
                    .padding(padding),
                shape = buttonShape
            )
        }
    }
}
