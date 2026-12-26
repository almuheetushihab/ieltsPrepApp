package com.ieltsprep.app.ui.base

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState

/** Collects one-time effects of a [BaseViewModel] inside a screen. */
@Composable
fun <S, E> CollectEffects(
    viewModel: BaseViewModel<S, E>,
    onEffect: (UiEffect) -> Unit,
) {
    val latestOnEffect by rememberUpdatedState(onEffect)
    LaunchedEffect(viewModel) {
        viewModel.effects.collect { latestOnEffect(it) }
    }
}
