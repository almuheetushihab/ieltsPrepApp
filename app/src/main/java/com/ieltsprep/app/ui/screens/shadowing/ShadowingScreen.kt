package com.ieltsprep.app.ui.screens.shadowing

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
import com.ieltsprep.app.ui.screens.shadowing.components.ShadowingBody
import com.ieltsprep.app.ui.theme.IeltsPrepTheme

@Composable
fun ShadowingScreen(
    onNavigate: (Destination) -> Unit,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ShadowingViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    CollectEffects(viewModel) { effect ->
        when (effect) {
            is UiEffect.Navigate -> onNavigate(effect.destination)
            UiEffect.NavigateBack -> onNavigateBack()
            is UiEffect.ShowMessage -> Unit // TODO: show a snackbar
        }
    }

    ShadowingContent(
        state = state,
        onEvent = viewModel::onEvent,
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}

@Composable
internal fun ShadowingContent(
    state: ShadowingUiState,
    onEvent: (ShadowingEvent) -> Unit,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    // TODO: move the title to strings.xml
    ScreenScaffold(title = "Shadowing", onNavigateBack = onNavigateBack, modifier = modifier) { padding ->
        ShadowingBody(state = state, modifier = Modifier.padding(padding))
    }
}

@Preview(showBackground = true)
@Composable
private fun ShadowingContentPreview() {
    IeltsPrepTheme {
        ShadowingContent(state = ShadowingUiState(), onEvent = {}, onNavigateBack = {})
    }
}
