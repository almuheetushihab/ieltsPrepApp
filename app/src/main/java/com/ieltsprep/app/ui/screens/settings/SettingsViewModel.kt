package com.ieltsprep.app.ui.screens.settings

import com.ieltsprep.app.ui.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    // TODO: inject use cases here
) : BaseViewModel<SettingsUiState, SettingsEvent>(SettingsUiState()) {

    override fun onEvent(event: SettingsEvent) {
        when (event) {
            SettingsEvent.Refresh -> Unit // TODO
        }
    }
}
