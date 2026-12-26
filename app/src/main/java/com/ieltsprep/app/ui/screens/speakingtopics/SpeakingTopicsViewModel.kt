package com.ieltsprep.app.ui.screens.speakingtopics

import com.ieltsprep.app.ui.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class SpeakingTopicsViewModel @Inject constructor(
    // TODO: inject use cases here
) : BaseViewModel<SpeakingTopicsUiState, SpeakingTopicsEvent>(SpeakingTopicsUiState()) {

    override fun onEvent(event: SpeakingTopicsEvent) {
        when (event) {
            SpeakingTopicsEvent.Refresh -> Unit // TODO
        }
    }
}
