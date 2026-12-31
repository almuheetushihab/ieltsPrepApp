package com.ieltsprep.app.ui.screens.splash

import androidx.lifecycle.viewModelScope
import com.ieltsprep.app.domain.usecase.app.InitializeAppDataUseCase
import com.ieltsprep.app.domain.usecase.reminder.ScheduleNextReminderUseCase
import com.ieltsprep.app.domain.usecase.user.IsOnboardingCompletedUseCase
import com.ieltsprep.app.ui.base.BaseViewModel
import com.ieltsprep.app.ui.base.UiEffect
import com.ieltsprep.app.ui.navigation.Destination
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val initializeAppData: InitializeAppDataUseCase,
    private val isOnboardingCompleted: IsOnboardingCompletedUseCase,
    private val scheduleNextReminder: ScheduleNextReminderUseCase,
) : BaseViewModel<SplashUiState, SplashEvent>(SplashUiState()) {

    init {
        start()
    }

    override fun onEvent(event: SplashEvent) {
        when (event) {
            SplashEvent.Retry -> start()
        }
    }

    private fun start() {
        viewModelScope.launch {
            initializeAppData()
            // Safety net: makes sure a reminder is pending after every app start.
            scheduleNextReminder()
            val next = if (isOnboardingCompleted()) Destination.Home else Destination.Onboarding
            sendEffect(UiEffect.Navigate(next))
        }
    }
}