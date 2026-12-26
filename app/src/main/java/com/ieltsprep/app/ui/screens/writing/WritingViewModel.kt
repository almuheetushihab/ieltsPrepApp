package com.ieltsprep.app.ui.screens.writing

import com.ieltsprep.app.ui.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class WritingViewModel @Inject constructor(
    // TODO: inject use cases here
) : BaseViewModel<WritingUiState, WritingEvent>(WritingUiState()) {

    override fun onEvent(event: WritingEvent) {
        when (event) {
            WritingEvent.Refresh -> Unit // TODO
        }
    }
}
