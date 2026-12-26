package com.ieltsprep.app.ui.screens.grammar

import com.ieltsprep.app.ui.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class GrammarViewModel @Inject constructor(
    // TODO: inject use cases here
) : BaseViewModel<GrammarUiState, GrammarEvent>(GrammarUiState()) {

    override fun onEvent(event: GrammarEvent) {
        when (event) {
            GrammarEvent.Refresh -> Unit // TODO
        }
    }
}
