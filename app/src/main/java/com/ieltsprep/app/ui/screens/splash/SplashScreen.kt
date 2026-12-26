package com.ieltsprep.app.ui.screens.splash

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import com.ieltsprep.app.ui.base.CollectEffects
import com.ieltsprep.app.ui.base.UiEffect
import com.ieltsprep.app.ui.navigation.Destination
import com.ieltsprep.app.ui.screens.splash.components.SplashLogo
import com.ieltsprep.app.ui.theme.IeltsPrepTheme

@Composable
fun SplashScreen(
    onNavigate: (Destination) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: SplashViewModel = hiltViewModel(),
) {
    CollectEffects(viewModel) { effect ->
        if (effect is UiEffect.Navigate) onNavigate(effect.destination)
    }
    SplashContent(modifier = modifier)
}

@Composable
internal fun SplashContent(modifier: Modifier = Modifier) {
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        SplashLogo()
    }
}

@Preview(showBackground = true)
@Composable
private fun SplashContentPreview() {
    IeltsPrepTheme { SplashContent() }
}
