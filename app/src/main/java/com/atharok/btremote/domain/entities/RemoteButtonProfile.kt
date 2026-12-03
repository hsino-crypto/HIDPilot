
package com.atharok.btremote.domain.entities

import androidx.annotation.StringRes
import com.atharok.btremote.R
import com.atharok.btremote.common.utils.DEFAULT_VISIBLE_REMOTE_BUTTONS

enum class RemoteButtonProfile(
    @StringRes val titleRes: Int,
    val defaultButtons: List<String>
) {
    BASIC(
        titleRes = R.string.remote_profile_basic,
        defaultButtons = DEFAULT_VISIBLE_REMOTE_BUTTONS
    ),

    MEDIA(
        titleRes = R.string.remote_profile_media,
        defaultButtons = listOf(
            "VolumeUpButton",
            "VolumeDownButton",
            "PlayPauseButton",
            "PreviousTrackButton",
            "NextTrackButton",
            "RewindButton",
            "ForwardButton"
        )
    ),

    SIMPLE(
        titleRes = R.string.remote_profile_simple,
        defaultButtons = listOf(
            "VolumeUpButton",
            "VolumeDownButton",
            "HomeButton",
            "BackButton"
        )
    )
}
