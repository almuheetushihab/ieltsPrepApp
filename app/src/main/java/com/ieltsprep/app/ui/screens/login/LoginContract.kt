package com.ieltsprep.app.ui.screens.login

/** What the screen shows. Add fields as the screen grows. */
data class LoginUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)

/** What the user can do on the screen. */
sealed interface LoginEvent {
    data object Refresh : LoginEvent
}
