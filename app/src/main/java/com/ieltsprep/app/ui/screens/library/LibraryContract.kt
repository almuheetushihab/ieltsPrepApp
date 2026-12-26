package com.ieltsprep.app.ui.screens.library

/** What the screen shows. Add fields as the screen grows. */
data class LibraryUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)

/** What the user can do on the screen. */
sealed interface LibraryEvent {
    data object Refresh : LibraryEvent
}
