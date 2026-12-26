package com.ieltsprep.app.ui.screens.practice

/** What the screen shows. Add fields as the screen grows. */
data class PracticeUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)

/** What the user can do on the screen. */
sealed interface PracticeEvent {
    data object Refresh : PracticeEvent
}
