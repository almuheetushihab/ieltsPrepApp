package com.ieltsprep.app.ui.screens.listening

import com.ieltsprep.app.ui.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ListeningViewModel @Inject constructor(
    // TODO: inject use cases here
) : BaseViewModel<ListeningUiState, ListeningEvent>(ListeningUiState()) {

    override fun onEvent(event: ListeningEvent) {
        when (event) {
            ListeningEvent.Refresh -> Unit // TODO
        }
    }
}
