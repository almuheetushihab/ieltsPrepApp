package com.ieltsprep.app.ui.screens.speakingsession

import androidx.lifecycle.SavedStateHandle
import androidx.navigation.toRoute
import com.ieltsprep.app.ui.base.BaseViewModel
import com.ieltsprep.app.ui.navigation.Destination
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class SpeakingSessionViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    // TODO: inject use cases here
) : BaseViewModel<SpeakingSessionUiState, SpeakingSessionEvent>(SpeakingSessionUiState()) {

    /** Arguments passed through navigation. */
    private val args = savedStateHandle.toRoute<Destination.SpeakingSession>()

    override fun onEvent(event: SpeakingSessionEvent) {
        when (event) {
            SpeakingSessionEvent.Refresh -> Unit // TODO
        }
    }
}
