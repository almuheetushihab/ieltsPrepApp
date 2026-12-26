package com.ieltsprep.app.ui.screens.login

import com.ieltsprep.app.ui.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    // TODO: inject use cases here
) : BaseViewModel<LoginUiState, LoginEvent>(LoginUiState()) {

    override fun onEvent(event: LoginEvent) {
        when (event) {
            LoginEvent.Refresh -> Unit // TODO
        }
    }
}
