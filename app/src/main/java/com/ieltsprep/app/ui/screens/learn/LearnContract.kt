package com.ieltsprep.app.ui.screens.learn

/** What the screen shows. Add fields as the screen grows. */
data class LearnUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)

/** What the user can do on the screen. */
sealed interface LearnEvent {
    data object Refresh : LearnEvent
}
