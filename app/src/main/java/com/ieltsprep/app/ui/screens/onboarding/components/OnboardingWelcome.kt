package com.ieltsprep.app.ui.screens.onboarding.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.ieltsprep.app.R
import com.ieltsprep.app.ui.components.PrimaryButton
import com.ieltsprep.app.ui.theme.Spacing

@Composable
internal fun OnboardingWelcome(
    isSaving: Boolean,
    onGetStarted: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.padding(Spacing.lg),
        verticalArrangement = Arrangement.spacedBy(Spacing.md, Alignment.CenterVertically),
        horizontalAlignment = Alignment.Start,
    ) {
        Text(text = stringResource(R.string.onboarding_title), style = MaterialTheme.typography.headlineMedium)
        Text(
            text = stringResource(R.string.onboarding_subtitle),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        PrimaryButton(
            text = stringResource(R.string.action_get_started),
            onClick = onGetStarted,
            isLoading = isSaving,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}
