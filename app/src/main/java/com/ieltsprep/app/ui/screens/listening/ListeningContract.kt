package com.ieltsprep.app.ui.screens.listening

/** What the screen shows. Add fields as the screen grows. */
data class ListeningUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)

/** What the user can do on the screen. */
sealed interface ListeningEvent {
    data object Refresh : ListeningEvent
}
