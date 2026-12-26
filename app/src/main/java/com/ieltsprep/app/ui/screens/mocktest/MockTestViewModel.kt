package com.ieltsprep.app.ui.screens.mocktest

import com.ieltsprep.app.ui.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class MockTestViewModel @Inject constructor(
    // TODO: inject use cases here
) : BaseViewModel<MockTestUiState, MockTestEvent>(MockTestUiState()) {

    override fun onEvent(event: MockTestEvent) {
        when (event) {
            MockTestEvent.Refresh -> Unit // TODO
        }
    }
}
