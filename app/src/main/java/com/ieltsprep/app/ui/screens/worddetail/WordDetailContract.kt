package com.ieltsprep.app.ui.screens.worddetail

/** What the screen shows. Add fields as the screen grows. */
data class WordDetailUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)

/** What the user can do on the screen. */
sealed interface WordDetailEvent {
    data object Refresh : WordDetailEvent
}
