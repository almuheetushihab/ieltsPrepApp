package com.ieltsprep.app.ui.screens.mocktest

/** What the screen shows. Add fields as the screen grows. */
data class MockTestUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)

/** What the user can do on the screen. */
sealed interface MockTestEvent {
    data object Refresh : MockTestEvent
}
