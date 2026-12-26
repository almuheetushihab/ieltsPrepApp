package com.ieltsprep.app.ui.screens.watching

import com.ieltsprep.app.ui.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class WatchingViewModel @Inject constructor(
    // TODO: inject use cases here
) : BaseViewModel<WatchingUiState, WatchingEvent>(WatchingUiState()) {

    override fun onEvent(event: WatchingEvent) {
        when (event) {
            WatchingEvent.Refresh -> Unit // TODO
        }
    }
}
