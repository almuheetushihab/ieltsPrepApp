package com.ieltsprep.app.ui.screens.achievements

import com.ieltsprep.app.ui.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class AchievementsViewModel @Inject constructor(
    // TODO: inject use cases here
) : BaseViewModel<AchievementsUiState, AchievementsEvent>(AchievementsUiState()) {

    override fun onEvent(event: AchievementsEvent) {
        when (event) {
            AchievementsEvent.Refresh -> Unit // TODO
        }
    }
}
