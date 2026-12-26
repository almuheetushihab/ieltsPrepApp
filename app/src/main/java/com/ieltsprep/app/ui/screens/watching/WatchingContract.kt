package com.ieltsprep.app.ui.screens.watching

/** What the screen shows. Add fields as the screen grows. */
data class WatchingUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)

/** What the user can do on the screen. */
sealed interface WatchingEvent {
    data object Refresh : WatchingEvent
}
