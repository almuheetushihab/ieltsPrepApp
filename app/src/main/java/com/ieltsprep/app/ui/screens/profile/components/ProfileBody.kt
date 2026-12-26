package com.ieltsprep.app.ui.screens.profile.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.ieltsprep.app.ui.components.PlaceholderContent
import com.ieltsprep.app.ui.screens.profile.ProfileUiState

/** Main content of the screen. Split it into smaller components in this folder. */
@Composable
internal fun ProfileBody(
    state: ProfileUiState,
    modifier: Modifier = Modifier,
) {
    // TODO: replace the placeholder with the real UI
    PlaceholderContent(title = "Profile", modifier = modifier)
}
