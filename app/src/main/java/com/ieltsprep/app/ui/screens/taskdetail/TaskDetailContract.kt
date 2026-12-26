package com.ieltsprep.app.ui.screens.taskdetail

/** What the screen shows. Add fields as the screen grows. */
data class TaskDetailUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)

/** What the user can do on the screen. */
sealed interface TaskDetailEvent {
    data object Refresh : TaskDetailEvent
}
