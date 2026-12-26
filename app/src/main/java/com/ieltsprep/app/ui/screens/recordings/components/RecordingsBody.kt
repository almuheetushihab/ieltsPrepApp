package com.ieltsprep.app.ui.screens.recordings.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.ieltsprep.app.ui.components.PlaceholderContent
import com.ieltsprep.app.ui.screens.recordings.RecordingsUiState

/** Main content of the screen. Split it into smaller components in this folder. */
@Composable
internal fun RecordingsBody(
    state: RecordingsUiState,
    modifier: Modifier = Modifier,
) {
    // TODO: replace the placeholder with the real UI
    PlaceholderContent(title = "My recordings", modifier = modifier)
}
