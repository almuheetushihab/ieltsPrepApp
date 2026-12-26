package com.ieltsprep.app.ui.screens.onboarding

import com.ieltsprep.app.domain.model.UserProfile

/**
 * Starts with defaults. Add the steps from the SRS here:
 * target band, exam date, exam type, class days and time, daily study time.
 */
data class OnboardingUiState(
    val profile: UserProfile = UserProfile.Default,
    val isSaving: Boolean = false,
)

sealed interface OnboardingEvent {
    data object OnGetStartedClick : OnboardingEvent
}
