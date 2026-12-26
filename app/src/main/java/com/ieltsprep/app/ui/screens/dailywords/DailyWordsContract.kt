package com.ieltsprep.app.ui.screens.dailywords

/** What the screen shows. Add fields as the screen grows. */
data class DailyWordsUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)

/** What the user can do on the screen. */
sealed interface DailyWordsEvent {
    data object Refresh : DailyWordsEvent
}
