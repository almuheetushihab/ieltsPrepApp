package com.ieltsprep.app.ui.screens.reading

import com.ieltsprep.app.ui.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ReadingViewModel @Inject constructor(
    // TODO: inject use cases here
) : BaseViewModel<ReadingUiState, ReadingEvent>(ReadingUiState()) {

    override fun onEvent(event: ReadingEvent) {
        when (event) {
            ReadingEvent.Refresh -> Unit // TODO
        }
    }
}
