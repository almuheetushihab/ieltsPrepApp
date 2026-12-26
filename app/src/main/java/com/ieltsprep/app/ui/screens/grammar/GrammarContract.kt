package com.ieltsprep.app.ui.screens.grammar

/** What the screen shows. Add fields as the screen grows. */
data class GrammarUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)

/** What the user can do on the screen. */
sealed interface GrammarEvent {
    data object Refresh : GrammarEvent
}
