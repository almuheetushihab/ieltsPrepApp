package com.ieltsprep.app.ui.screens.practice

import com.ieltsprep.app.ui.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class PracticeViewModel @Inject constructor(
    // TODO: inject use cases here
) : BaseViewModel<PracticeUiState, PracticeEvent>(PracticeUiState()) {

    override fun onEvent(event: PracticeEvent) {
        when (event) {
            PracticeEvent.Refresh -> Unit // TODO
        }
    }
}
