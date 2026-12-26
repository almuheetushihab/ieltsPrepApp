package com.ieltsprep.app.ui.screens.feedback

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ieltsprep.app.ui.base.CollectEffects
import com.ieltsprep.app.ui.base.UiEffect
import com.ieltsprep.app.ui.components.ScreenScaffold
import com.ieltsprep.app.ui.navigation.Destination
import com.ieltsprep.app.ui.screens.feedback.components.FeedbackBody
import com.ieltsprep.app.ui.theme.IeltsPrepTheme

@Composable
fun FeedbackScreen(
    onNavigate: (Destination) -> Unit,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: FeedbackViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    CollectEffects(viewModel) { effect ->
        when (effect) {
            is UiEffect.Navigate -> onNavigate(effect.destination)
            UiEffect.NavigateBack -> onNavigateBack()
            is UiEffect.ShowMessage -> Unit // TODO: show a snackbar
        }
    }

    FeedbackContent(
        state = state,
        onEvent = viewModel::onEvent,
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}

@Composable
internal fun FeedbackContent(
    state: FeedbackUiState,
    onEvent: (FeedbackEvent) -> Unit,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    // TODO: move the title to strings.xml
    ScreenScaffold(title = "Feedback", onNavigateBack = onNavigateBack, modifier = modifier) { padding ->
        FeedbackBody(state = state, modifier = Modifier.padding(padding))
    }
}

@Preview(showBackground = true)
@Composable
private fun FeedbackContentPreview() {
    IeltsPrepTheme {
        FeedbackContent(state = FeedbackUiState(), onEvent = {}, onNavigateBack = {})
    }
}
