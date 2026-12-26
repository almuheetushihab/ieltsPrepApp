package com.ieltsprep.app.ui.screens.learn

import com.ieltsprep.app.ui.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class LearnViewModel @Inject constructor(
    // TODO: inject use cases here
) : BaseViewModel<LearnUiState, LearnEvent>(LearnUiState()) {

    override fun onEvent(event: LearnEvent) {
        when (event) {
            LearnEvent.Refresh -> Unit // TODO
        }
    }
}
