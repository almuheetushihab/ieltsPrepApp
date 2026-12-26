package com.ieltsprep.app.ui.screens.wordlist

/** What the screen shows. Add fields as the screen grows. */
data class WordListUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)

/** What the user can do on the screen. */
sealed interface WordListEvent {
    data object Refresh : WordListEvent
}
