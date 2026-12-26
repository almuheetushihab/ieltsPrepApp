package com.ieltsprep.app.ui.screens.recordings

/** What the screen shows. Add fields as the screen grows. */
data class RecordingsUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)

/** What the user can do on the screen. */
sealed interface RecordingsEvent {
    data object Refresh : RecordingsEvent
}
