package com.ieltsprep.app.ui.screens.shadowing

/** What the screen shows. Add fields as the screen grows. */
data class ShadowingUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)

/** What the user can do on the screen. */
sealed interface ShadowingEvent {
    data object Refresh : ShadowingEvent
}
