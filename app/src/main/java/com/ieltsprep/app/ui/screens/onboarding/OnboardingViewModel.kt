package com.ieltsprep.app.ui.screens.onboarding

import androidx.lifecycle.viewModelScope
import com.ieltsprep.app.domain.usecase.user.CompleteOnboardingUseCase
import com.ieltsprep.app.ui.base.BaseViewModel
import com.ieltsprep.app.ui.base.UiEffect
import com.ieltsprep.app.ui.navigation.Destination
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import java.time.Clock
import java.time.LocalDate
import javax.inject.Inject

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val completeOnboarding: CompleteOnboardingUseCase,
    clock: Clock,
) : BaseViewModel<OnboardingUiState, OnboardingEvent>(
    OnboardingUiState(minExamDate = LocalDate.now(clock)),
) {

    override fun onEvent(event: OnboardingEvent) {
        when (event) {
            OnboardingEvent.OnNextClick -> goNext()
            OnboardingEvent.OnBackClick -> goBack()
            is OnboardingEvent.OnNameChange -> updateState { copy(name = event.name.take(MAX_NAME_LENGTH)) }
            is OnboardingEvent.OnTargetBandChange -> updateState { copy(targetBand = event.band) }
            is OnboardingEvent.OnExamTypeChange -> updateState { copy(examType = event.type) }
            is OnboardingEvent.OnExamDateSelected -> updateState { copy(examDate = event.date) }
            is OnboardingEvent.OnExamDateNotBookedChange -> updateState { copy(examDateNotBooked = event.notBooked) }
            is OnboardingEvent.OnHasClassesChange -> updateState { copy(hasClasses = event.hasClasses) }
            is OnboardingEvent.OnClassDayToggle -> updateState {
                copy(classDays = if (event.day in classDays) classDays - event.day else classDays + event.day)
            }
            is OnboardingEvent.OnClassStartChange -> updateState { copy(classStartMinutes = event.minutes) }
            is OnboardingEvent.OnClassEndChange -> updateState { copy(classEndMinutes = event.minutes) }
            is OnboardingEvent.OnDailyMinutesChange -> updateState { copy(dailyMinutes = event.minutes) }
        }
    }

    private fun goNext() {
        val current = uiState.value
        if (!current.canContinue) return
        val next = current.step.next
        if (next == null) finish() else updateState { copy(step = next) }
    }

    private fun goBack() {
        val previous = uiState.value.step.previous ?: return
        updateState { copy(step = previous) }
    }

    private fun finish() {
        updateState { copy(isSaving = true, saveFailed = false) }
        viewModelScope.launch {
            try {
                completeOnboarding(uiState.value.toProfile())
                sendEffect(UiEffect.Navigate(Destination.Home))
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                updateState { copy(isSaving = false, saveFailed = true) }
            }
        }
    }

    private companion object {
        const val MAX_NAME_LENGTH = 40
    }
}
