package com.ieltsprep.app.ui.screens.worddetail.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.ieltsprep.app.ui.components.PlaceholderContent
import com.ieltsprep.app.ui.screens.worddetail.WordDetailUiState

/** Main content of the screen. Split it into smaller components in this folder. */
@Composable
internal fun WordDetailBody(
    state: WordDetailUiState,
    modifier: Modifier = Modifier,
) {
    // TODO: replace the placeholder with the real UI
    PlaceholderContent(title = "Word", modifier = modifier)
}
