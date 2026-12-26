package com.ieltsprep.app.ui.screens.dailywords.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.ieltsprep.app.ui.components.PlaceholderContent
import com.ieltsprep.app.ui.screens.dailywords.DailyWordsUiState

/** Main content of the screen. Split it into smaller components in this folder. */
@Composable
internal fun DailyWordsBody(
    state: DailyWordsUiState,
    modifier: Modifier = Modifier,
) {
    // TODO: replace the placeholder with the real UI
    PlaceholderContent(title = "Daily words", modifier = modifier)
}
