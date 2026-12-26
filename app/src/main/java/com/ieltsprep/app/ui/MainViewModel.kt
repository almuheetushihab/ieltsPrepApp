package com.ieltsprep.app.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ieltsprep.app.domain.model.ThemeMode
import com.ieltsprep.app.domain.usecase.user.ObservePreferencesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

/** App wide state: only the theme for now. */
@HiltViewModel
class MainViewModel @Inject constructor(
    observePreferences: ObservePreferencesUseCase,
) : ViewModel() {

    val themeMode: StateFlow<ThemeMode> = observePreferences()
        .map { it.themeMode }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ThemeMode.SYSTEM)
}
