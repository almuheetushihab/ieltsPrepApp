package com.ieltsprep.app.ui.screens.profile

/** What the screen shows. Add fields as the screen grows. */
data class ProfileUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)

/** What the user can do on the screen. */
sealed interface ProfileEvent {
    data object Refresh : ProfileEvent
}
