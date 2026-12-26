package com.ieltsprep.app.ui.screens.onboarding

import androidx.lifecycle.viewModelScope
import com.ieltsprep.app.domain.usecase.user.CompleteOnboardingUseCase
import com.ieltsprep.app.ui.base.BaseViewModel
import com.ieltsprep.app.ui.base.UiEffect
import com.ieltsprep.app.ui.navigation.Destination
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val completeOnboarding: CompleteOnboardingUseCase,
) : BaseViewModel<OnboardingUiState, OnboardingEvent>(OnboardingUiState()) {

    override fun onEvent(event: OnboardingEvent) {
        when (event) {
            OnboardingEvent.OnGetStartedClick -> finish()
        }
    }

    private fun finish() {
        if (uiState.value.isSaving) return
        updateState { copy(isSaving = true) }
        viewModelScope.launch {
            completeOnboarding(uiState.value.profile)
            sendEffect(UiEffect.Navigate(Destination.Home))
        }
    }
}
