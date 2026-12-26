package com.ieltsprep.app.ui.screens.shadowing

import com.ieltsprep.app.ui.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ShadowingViewModel @Inject constructor(
    // TODO: inject use cases here
) : BaseViewModel<ShadowingUiState, ShadowingEvent>(ShadowingUiState()) {

    override fun onEvent(event: ShadowingEvent) {
        when (event) {
            ShadowingEvent.Refresh -> Unit // TODO
        }
    }
}
