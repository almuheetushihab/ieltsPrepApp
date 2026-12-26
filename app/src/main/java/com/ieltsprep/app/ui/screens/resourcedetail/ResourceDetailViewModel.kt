package com.ieltsprep.app.ui.screens.resourcedetail

import androidx.lifecycle.SavedStateHandle
import androidx.navigation.toRoute
import com.ieltsprep.app.ui.base.BaseViewModel
import com.ieltsprep.app.ui.navigation.Destination
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ResourceDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    // TODO: inject use cases here
) : BaseViewModel<ResourceDetailUiState, ResourceDetailEvent>(ResourceDetailUiState()) {

    /** Arguments passed through navigation. */
    private val args = savedStateHandle.toRoute<Destination.ResourceDetail>()

    override fun onEvent(event: ResourceDetailEvent) {
        when (event) {
            ResourceDetailEvent.Refresh -> Unit // TODO
        }
    }
}
