package com.ieltsprep.app.ui.screens.settings

/** What the screen shows. Add fields as the screen grows. */
data class SettingsUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)

/** What the user can do on the screen. */
sealed interface SettingsEvent {
    data object Refresh : SettingsEvent
}
