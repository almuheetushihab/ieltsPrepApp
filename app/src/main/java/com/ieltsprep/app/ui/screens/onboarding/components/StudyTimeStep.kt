package com.ieltsprep.app.ui.screens.onboarding.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.ieltsprep.app.R
import com.ieltsprep.app.ui.theme.Spacing

private val StudyTimeOptions = listOf(30, 60, 90, 120, 180)

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun StudyTimeStep(
    dailyMinutes: Int,
    onDailyMinutesChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    OnboardingStepLayout(
        title = stringResource(R.string.onboarding_study_title),
        subtitle = stringResource(R.string.onboarding_study_subtitle),
        modifier = modifier,
    ) {
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(Spacing.sm),
            verticalArrangement = Arrangement.spacedBy(Spacing.sm),
        ) {
            StudyTimeOptions.forEach { minutes ->
                FilterChip(
                    selected = minutes == dailyMinutes,
                    onClick = { onDailyMinutesChange(minutes) },
                    label = { Text(stringResource(R.string.daily_minutes_format, minutes)) },
                )
            }
        }
        Text(
            text = stringResource(R.string.onboarding_study_hint),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
