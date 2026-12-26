package com.ieltsprep.app.ui.screens.revision

import com.ieltsprep.app.ui.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class RevisionViewModel @Inject constructor(
    // TODO: inject use cases here
) : BaseViewModel<RevisionUiState, RevisionEvent>(RevisionUiState()) {

    override fun onEvent(event: RevisionEvent) {
        when (event) {
            RevisionEvent.Refresh -> Unit // TODO
        }
    }
}
