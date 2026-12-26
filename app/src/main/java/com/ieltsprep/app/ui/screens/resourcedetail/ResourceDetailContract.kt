package com.ieltsprep.app.ui.screens.resourcedetail

/** What the screen shows. Add fields as the screen grows. */
data class ResourceDetailUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)

/** What the user can do on the screen. */
sealed interface ResourceDetailEvent {
    data object Refresh : ResourceDetailEvent
}
