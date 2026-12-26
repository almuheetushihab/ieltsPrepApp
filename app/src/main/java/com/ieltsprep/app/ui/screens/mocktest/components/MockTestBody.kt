package com.ieltsprep.app.ui.screens.mocktest.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.ieltsprep.app.ui.components.PlaceholderContent
import com.ieltsprep.app.ui.screens.mocktest.MockTestUiState

/** Main content of the screen. Split it into smaller components in this folder. */
@Composable
internal fun MockTestBody(
    state: MockTestUiState,
    modifier: Modifier = Modifier,
) {
    // TODO: replace the placeholder with the real UI
    PlaceholderContent(title = "Mock test", modifier = modifier)
}
