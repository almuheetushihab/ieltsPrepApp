package com.ieltsprep.app.ui.screens.login.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.ieltsprep.app.ui.components.PlaceholderContent
import com.ieltsprep.app.ui.screens.login.LoginUiState

/** Main content of the screen. Split it into smaller components in this folder. */
@Composable
internal fun LoginBody(
    state: LoginUiState,
    modifier: Modifier = Modifier,
) {
    // TODO: replace the placeholder with the real UI
    PlaceholderContent(title = "Log in", modifier = modifier)
}
