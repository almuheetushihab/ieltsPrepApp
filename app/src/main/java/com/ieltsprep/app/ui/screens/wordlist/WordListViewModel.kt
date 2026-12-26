package com.ieltsprep.app.ui.screens.wordlist

import com.ieltsprep.app.ui.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class WordListViewModel @Inject constructor(
    // TODO: inject use cases here
) : BaseViewModel<WordListUiState, WordListEvent>(WordListUiState()) {

    override fun onEvent(event: WordListEvent) {
        when (event) {
            WordListEvent.Refresh -> Unit // TODO
        }
    }
}
