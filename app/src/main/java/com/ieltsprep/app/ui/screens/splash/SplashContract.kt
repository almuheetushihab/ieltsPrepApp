package com.ieltsprep.app.ui.screens.splash

data class SplashUiState(
    val isLoading: Boolean = true,
)

sealed interface SplashEvent {
    data object Retry : SplashEvent
}
