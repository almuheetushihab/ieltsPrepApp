package com.ieltsprep.app.ui.screens.profile

import com.ieltsprep.app.ui.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    // TODO: inject use cases here
) : BaseViewModel<ProfileUiState, ProfileEvent>(ProfileUiState()) {

    override fun onEvent(event: ProfileEvent) {
        when (event) {
            ProfileEvent.Refresh -> Unit // TODO
        }
    }
}
