package com.ieltsprep.app.ui.screens.library.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.ieltsprep.app.ui.components.PlaceholderContent
import com.ieltsprep.app.ui.screens.library.LibraryUiState

/** Main content of the screen. Split it into smaller components in this folder. */
@Composable
internal fun LibraryBody(
    state: LibraryUiState,
    modifier: Modifier = Modifier,
) {
    // TODO: replace the placeholder with the real UI
    PlaceholderContent(title = "Library", modifier = modifier)
}
