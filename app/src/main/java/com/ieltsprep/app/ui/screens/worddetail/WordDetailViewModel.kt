package com.ieltsprep.app.ui.screens.worddetail

import androidx.lifecycle.SavedStateHandle
import androidx.navigation.toRoute
import com.ieltsprep.app.ui.base.BaseViewModel
import com.ieltsprep.app.ui.navigation.Destination
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class WordDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    // TODO: inject use cases here
) : BaseViewModel<WordDetailUiState, WordDetailEvent>(WordDetailUiState()) {

    /** Arguments passed through navigation. */
    private val args = savedStateHandle.toRoute<Destination.WordDetail>()

    override fun onEvent(event: WordDetailEvent) {
        when (event) {
            WordDetailEvent.Refresh -> Unit // TODO
        }
    }
}
