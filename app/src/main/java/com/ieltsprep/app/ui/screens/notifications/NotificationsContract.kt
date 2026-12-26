package com.ieltsprep.app.ui.screens.notifications

/** What the screen shows. Add fields as the screen grows. */
data class NotificationsUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)

/** What the user can do on the screen. */
sealed interface NotificationsEvent {
    data object Refresh : NotificationsEvent
}
