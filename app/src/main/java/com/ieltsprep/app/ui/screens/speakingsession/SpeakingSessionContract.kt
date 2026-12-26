package com.ieltsprep.app.ui.screens.speakingsession

/** What the screen shows. Add fields as the screen grows. */
data class SpeakingSessionUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)

/** What the user can do on the screen. */
sealed interface SpeakingSessionEvent {
    data object Refresh : SpeakingSessionEvent
}
