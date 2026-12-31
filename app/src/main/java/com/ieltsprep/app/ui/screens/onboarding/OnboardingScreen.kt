package com.ieltsprep.app.ui.screens.onboarding

import android.Manifest
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ieltsprep.app.core.util.needsNotificationPermission
import com.ieltsprep.app.ui.base.CollectEffects
import com.ieltsprep.app.ui.base.UiEffect
import com.ieltsprep.app.ui.navigation.Destination
import com.ieltsprep.app.ui.screens.onboarding.components.ClassScheduleStep
import com.ieltsprep.app.ui.screens.onboarding.components.ExamDateStep
import com.ieltsprep.app.ui.screens.onboarding.components.OnboardingBottomBar
import com.ieltsprep.app.ui.screens.onboarding.components.OnboardingTopBar
import com.ieltsprep.app.ui.screens.onboarding.components.OnboardingWelcome
import com.ieltsprep.app.ui.screens.onboarding.components.ProfileStep
import com.ieltsprep.app.ui.screens.onboarding.components.StudyTimeStep
import com.ieltsprep.app.ui.theme.IeltsPrepTheme

@Composable
fun OnboardingScreen(
    onNavigate: (Destination) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: OnboardingViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    CollectEffects(viewModel) { effect ->
        if (effect is UiEffect.Navigate) onNavigate(effect.destination)
    }

    // The system back button goes one step back instead of closing the app.
    BackHandler(enabled = state.step != OnboardingStep.WELCOME && !state.isSaving) {
        viewModel.onEvent(OnboardingEvent.OnBackClick)
    }

    // Asks for the notification permission once, when the user presses Finish.
    // Reminders need it on Android 13+. The plan is saved whatever the answer is.
    val context = LocalContext.current
    val permissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) {
        viewModel.onEvent(OnboardingEvent.OnNextClick)
    }

    OnboardingContent(
        state = state,
        onEvent = { event ->
            if (event == OnboardingEvent.OnNextClick && state.step.isLast && context.needsNotificationPermission()) {
                permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            } else {
                viewModel.onEvent(event)
            }
        },
        modifier = modifier,
    )
}

@Composable
internal fun OnboardingContent(
    state: OnboardingUiState,
    onEvent: (OnboardingEvent) -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            if (state.step != OnboardingStep.WELCOME) {
                OnboardingTopBar(
                    stepNumber = state.step.ordinal,
                    totalSteps = OnboardingStep.INPUT_STEP_COUNT,
                    onBackClick = { onEvent(OnboardingEvent.OnBackClick) },
                )
            }
        },
        bottomBar = {
            OnboardingBottomBar(
                step = state.step,
                canContinue = state.canContinue,
                isSaving = state.isSaving,
                saveFailed = state.saveFailed,
                onNextClick = { onEvent(OnboardingEvent.OnNextClick) },
            )
        },
    ) { padding ->
        AnimatedContent(
            targetState = state.step,
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            transitionSpec = {
                val forward = targetState.ordinal > initialState.ordinal
                (slideInHorizontally { if (forward) it / 4 else -it / 4 } + fadeIn()) togetherWith
                        (slideOutHorizontally { if (forward) -it / 4 else it / 4 } + fadeOut())
            },
            label = "onboarding_step",
        ) { step ->
            when (step) {
                OnboardingStep.WELCOME -> OnboardingWelcome()

                OnboardingStep.PROFILE -> ProfileStep(
                    name = state.name,
                    targetBand = state.targetBand,
                    examType = state.examType,
                    onNameChange = { onEvent(OnboardingEvent.OnNameChange(it)) },
                    onTargetBandChange = { onEvent(OnboardingEvent.OnTargetBandChange(it)) },
                    onExamTypeChange = { onEvent(OnboardingEvent.OnExamTypeChange(it)) },
                )

                OnboardingStep.EXAM_DATE -> ExamDateStep(
                    examDate = state.examDate,
                    examDateNotBooked = state.examDateNotBooked,
                    minDate = state.minExamDate,
                    onExamDateSelected = { onEvent(OnboardingEvent.OnExamDateSelected(it)) },
                    onNotBookedChange = { onEvent(OnboardingEvent.OnExamDateNotBookedChange(it)) },
                )

                OnboardingStep.CLASS_SCHEDULE -> ClassScheduleStep(
                    hasClasses = state.hasClasses,
                    classDays = state.classDays,
                    classStartMinutes = state.classStartMinutes,
                    classEndMinutes = state.classEndMinutes,
                    isTimeValid = state.isClassTimeValid,
                    onHasClassesChange = { onEvent(OnboardingEvent.OnHasClassesChange(it)) },
                    onDayToggle = { onEvent(OnboardingEvent.OnClassDayToggle(it)) },
                    onStartChange = { onEvent(OnboardingEvent.OnClassStartChange(it)) },
                    onEndChange = { onEvent(OnboardingEvent.OnClassEndChange(it)) },
                )

                OnboardingStep.STUDY_TIME -> StudyTimeStep(
                    dailyMinutes = state.dailyMinutes,
                    onDailyMinutesChange = { onEvent(OnboardingEvent.OnDailyMinutesChange(it)) },
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun OnboardingWelcomePreview() {
    IeltsPrepTheme { OnboardingContent(state = OnboardingUiState(), onEvent = {}) }
}

@Preview(showBackground = true)
@Composable
private fun OnboardingProfilePreview() {
    IeltsPrepTheme {
        OnboardingContent(
            state = OnboardingUiState(step = OnboardingStep.PROFILE, name = "Shihab"),
            onEvent = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun OnboardingClassSchedulePreview() {
    IeltsPrepTheme {
        OnboardingContent(state = OnboardingUiState(step = OnboardingStep.CLASS_SCHEDULE), onEvent = {})
    }
}