package com.ieltsprep.app.ui.screens.resourcedetail.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.ieltsprep.app.ui.components.PlaceholderContent
import com.ieltsprep.app.ui.screens.resourcedetail.ResourceDetailUiState

/** Main content of the screen. Split it into smaller components in this folder. */
@Composable
internal fun ResourceDetailBody(
    state: ResourceDetailUiState,
    modifier: Modifier = Modifier,
) {
    // TODO: replace the placeholder with the real UI
    PlaceholderContent(title = "Resource", modifier = modifier)
}
