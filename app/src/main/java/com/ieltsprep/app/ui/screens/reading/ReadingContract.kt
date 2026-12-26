package com.ieltsprep.app.ui.screens.reading

/** What the screen shows. Add fields as the screen grows. */
data class ReadingUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)

/** What the user can do on the screen. */
sealed interface ReadingEvent {
    data object Refresh : ReadingEvent
}
