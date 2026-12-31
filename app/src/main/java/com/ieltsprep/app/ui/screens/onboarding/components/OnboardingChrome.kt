package com.ieltsprep.app.ui.screens.onboarding.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.ieltsprep.app.R
import com.ieltsprep.app.ui.components.PrimaryButton
import com.ieltsprep.app.ui.screens.onboarding.OnboardingStep
import com.ieltsprep.app.ui.theme.Spacing

/** Back button, "Step 2 of 4" and a progress bar. Shown after the welcome step. */
@Composable
internal fun OnboardingTopBar(
    stepNumber: Int,
    totalSteps: Int,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = Spacing.sm),
        verticalArrangement = Arrangement.spacedBy(Spacing.xs),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBackClick) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = stringResource(R.string.action_back),
                )
            }
            Text(
                text = stringResource(R.string.onboarding_step_format, stepNumber, totalSteps),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        LinearProgressIndicator(
            progress = { stepNumber.toFloat() / totalSteps },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = Spacing.sm),
        )
    }
}

/** The one main action of the screen. Moves up with the keyboard. */
@Composable
internal fun OnboardingBottomBar(
    step: OnboardingStep,
    canContinue: Boolean,
    isSaving: Boolean,
    saveFailed: Boolean,
    onNextClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val label = when (step) {
        OnboardingStep.WELCOME -> R.string.action_get_started
        OnboardingStep.STUDY_TIME -> R.string.action_finish
        else -> R.string.action_next
    }
    Surface(modifier = modifier.imePadding().navigationBarsPadding()) {
        Column(
            modifier = Modifier.padding(Spacing.md),
            verticalArrangement = Arrangement.spacedBy(Spacing.sm),
        ) {
            if (saveFailed) {
                Text(
                    text = stringResource(R.string.onboarding_save_failed),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.error,
                )
            }
            PrimaryButton(
                text = stringResource(label),
                onClick = onNextClick,
                enabled = canContinue,
                isLoading = isSaving,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}
