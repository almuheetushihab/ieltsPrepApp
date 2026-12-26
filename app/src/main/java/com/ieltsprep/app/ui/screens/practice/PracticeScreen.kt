package com.ieltsprep.app.ui.screens.practice

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ieltsprep.app.ui.base.CollectEffects
import com.ieltsprep.app.ui.base.UiEffect
import com.ieltsprep.app.ui.components.ScreenScaffold
import com.ieltsprep.app.ui.navigation.Destination
import com.ieltsprep.app.ui.screens.practice.components.PracticeBody
import com.ieltsprep.app.ui.theme.IeltsPrepTheme

@Composable
fun PracticeScreen(
    onNavigate: (Destination) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: PracticeViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    CollectEffects(viewModel) { effect ->
        when (effect) {
            is UiEffect.Navigate -> onNavigate(effect.destination)
            UiEffect.NavigateBack -> Unit
            is UiEffect.ShowMessage -> Unit // TODO: show a snackbar
        }
    }

    PracticeContent(state = state, onEvent = viewModel::onEvent, modifier = modifier)
}

@Composable
internal fun PracticeContent(
    state: PracticeUiState,
    onEvent: (PracticeEvent) -> Unit,
    modifier: Modifier = Modifier,
) {
    // TODO: move the title to strings.xml
    ScreenScaffold(title = "Practice", modifier = modifier) { padding ->
        PracticeBody(state = state, modifier = Modifier.padding(padding))
    }
}

@Preview(showBackground = true)
@Composable
private fun PracticeContentPreview() {
    IeltsPrepTheme {
        PracticeContent(state = PracticeUiState(), onEvent = {})
    }
}
