package com.ieltsprep.app.ui.screens.notifications

import com.ieltsprep.app.ui.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class NotificationsViewModel @Inject constructor(
    // TODO: inject use cases here
) : BaseViewModel<NotificationsUiState, NotificationsEvent>(NotificationsUiState()) {

    override fun onEvent(event: NotificationsEvent) {
        when (event) {
            NotificationsEvent.Refresh -> Unit // TODO
        }
    }
}
