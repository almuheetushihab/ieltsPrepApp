package com.ieltsprep.app.ui.screens.onboarding

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ieltsprep.app.ui.base.CollectEffects
import com.ieltsprep.app.ui.base.UiEffect
import com.ieltsprep.app.ui.navigation.Destination
import com.ieltsprep.app.ui.screens.onboarding.components.OnboardingWelcome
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

    OnboardingContent(state = state, onEvent = viewModel::onEvent, modifier = modifier)
}

@Composable
internal fun OnboardingContent(
    state: OnboardingUiState,
    onEvent: (OnboardingEvent) -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(modifier = modifier) { padding ->
        OnboardingWelcome(
            isSaving = state.isSaving,
            onGetStarted = { onEvent(OnboardingEvent.OnGetStartedClick) },
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun OnboardingContentPreview() {
    IeltsPrepTheme { OnboardingContent(state = OnboardingUiState(), onEvent = {}) }
}
