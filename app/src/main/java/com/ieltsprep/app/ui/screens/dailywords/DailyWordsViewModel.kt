package com.ieltsprep.app.ui.screens.dailywords

import com.ieltsprep.app.ui.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class DailyWordsViewModel @Inject constructor(
    // TODO: inject use cases here
) : BaseViewModel<DailyWordsUiState, DailyWordsEvent>(DailyWordsUiState()) {

    override fun onEvent(event: DailyWordsEvent) {
        when (event) {
            DailyWordsEvent.Refresh -> Unit // TODO
        }
    }
}
