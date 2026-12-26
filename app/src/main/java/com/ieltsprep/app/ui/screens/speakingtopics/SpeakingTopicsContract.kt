package com.ieltsprep.app.ui.screens.speakingtopics

/** What the screen shows. Add fields as the screen grows. */
data class SpeakingTopicsUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)

/** What the user can do on the screen. */
sealed interface SpeakingTopicsEvent {
    data object Refresh : SpeakingTopicsEvent
}
