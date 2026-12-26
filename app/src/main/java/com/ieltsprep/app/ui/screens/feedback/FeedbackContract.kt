package com.ieltsprep.app.ui.screens.feedback

/** What the screen shows. Add fields as the screen grows. */
data class FeedbackUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)

/** What the user can do on the screen. */
sealed interface FeedbackEvent {
    data object Refresh : FeedbackEvent
}
