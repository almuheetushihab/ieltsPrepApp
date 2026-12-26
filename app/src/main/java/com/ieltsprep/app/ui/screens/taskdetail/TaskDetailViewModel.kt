package com.ieltsprep.app.ui.screens.taskdetail

import androidx.lifecycle.SavedStateHandle
import androidx.navigation.toRoute
import com.ieltsprep.app.ui.base.BaseViewModel
import com.ieltsprep.app.ui.navigation.Destination
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class TaskDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    // TODO: inject use cases here
) : BaseViewModel<TaskDetailUiState, TaskDetailEvent>(TaskDetailUiState()) {

    /** Arguments passed through navigation. */
    private val args = savedStateHandle.toRoute<Destination.TaskDetail>()

    override fun onEvent(event: TaskDetailEvent) {
        when (event) {
            TaskDetailEvent.Refresh -> Unit // TODO
        }
    }
}
