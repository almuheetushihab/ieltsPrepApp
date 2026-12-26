package com.ieltsprep.app.ui.screens.feedback.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.ieltsprep.app.ui.components.PlaceholderContent
import com.ieltsprep.app.ui.screens.feedback.FeedbackUiState

/** Main content of the screen. Split it into smaller components in this folder. */
@Composable
internal fun FeedbackBody(
    state: FeedbackUiState,
    modifier: Modifier = Modifier,
) {
    // TODO: replace the placeholder with the real UI
    PlaceholderContent(title = "Feedback", modifier = modifier)
}
