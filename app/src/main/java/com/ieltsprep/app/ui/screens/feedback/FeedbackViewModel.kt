package com.ieltsprep.app.ui.screens.feedback

import com.ieltsprep.app.ui.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class FeedbackViewModel @Inject constructor(
    // TODO: inject use cases here
) : BaseViewModel<FeedbackUiState, FeedbackEvent>(FeedbackUiState()) {

    override fun onEvent(event: FeedbackEvent) {
        when (event) {
            FeedbackEvent.Refresh -> Unit // TODO
        }
    }
}
