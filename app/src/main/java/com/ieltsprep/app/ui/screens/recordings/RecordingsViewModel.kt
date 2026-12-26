package com.ieltsprep.app.ui.screens.recordings

import com.ieltsprep.app.ui.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class RecordingsViewModel @Inject constructor(
    // TODO: inject use cases here
) : BaseViewModel<RecordingsUiState, RecordingsEvent>(RecordingsUiState()) {

    override fun onEvent(event: RecordingsEvent) {
        when (event) {
            RecordingsEvent.Refresh -> Unit // TODO
        }
    }
}
