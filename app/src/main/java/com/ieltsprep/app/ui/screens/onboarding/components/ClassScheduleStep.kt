package com.ieltsprep.app.ui.screens.onboarding.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.ieltsprep.app.R
import com.ieltsprep.app.core.util.toTimeLabel
import com.ieltsprep.app.ui.components.AppTimePickerDialog
import com.ieltsprep.app.ui.theme.Spacing
import java.time.DayOfWeek
import java.time.format.TextStyle
import java.util.Locale

/** The week starts on Saturday in Bangladesh. */
private val WeekOrder = listOf(
    DayOfWeek.SATURDAY,
    DayOfWeek.SUNDAY,
    DayOfWeek.MONDAY,
    DayOfWeek.TUESDAY,
    DayOfWeek.WEDNESDAY,
    DayOfWeek.THURSDAY,
    DayOfWeek.FRIDAY,
)

private enum class TimeTarget { START, END }

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun ClassScheduleStep(
    hasClasses: Boolean,
    classDays: Set<DayOfWeek>,
    classStartMinutes: Int,
    classEndMinutes: Int,
    isTimeValid: Boolean,
    onHasClassesChange: (Boolean) -> Unit,
    onDayToggle: (DayOfWeek) -> Unit,
    onStartChange: (Int) -> Unit,
    onEndChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    var pickerTarget by remember { mutableStateOf<TimeTarget?>(null) }

    OnboardingStepLayout(
        title = stringResource(R.string.onboarding_classes_title),
        subtitle = stringResource(R.string.onboarding_classes_subtitle),
        modifier = modifier,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = stringResource(R.string.onboarding_has_classes),
                style = MaterialTheme.typography.titleMedium,
            )
            Switch(checked = hasClasses, onCheckedChange = onHasClassesChange)
        }

        if (hasClasses) {
            OnboardingSectionLabel(stringResource(R.string.onboarding_class_days))
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(Spacing.sm),
                verticalArrangement = Arrangement.spacedBy(Spacing.sm),
            ) {
                WeekOrder.forEach { day ->
                    FilterChip(
                        selected = day in classDays,
                        onClick = { onDayToggle(day) },
                        label = { Text(day.getDisplayName(TextStyle.SHORT, Locale.getDefault())) },
                    )
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(Spacing.md)) {
                TimeField(
                    label = stringResource(R.string.onboarding_class_start),
                    minutes = classStartMinutes,
                    onClick = { pickerTarget = TimeTarget.START },
                )
                TimeField(
                    label = stringResource(R.string.onboarding_class_end),
                    minutes = classEndMinutes,
                    onClick = { pickerTarget = TimeTarget.END },
                )
            }

            if (!isTimeValid) {
                Text(
                    text = stringResource(R.string.onboarding_class_time_error),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.error,
                )
            }
        }
    }

    pickerTarget?.let { target ->
        AppTimePickerDialog(
            initialMinutes = if (target == TimeTarget.START) classStartMinutes else classEndMinutes,
            onConfirm = { minutes ->
                if (target == TimeTarget.START) onStartChange(minutes) else onEndChange(minutes)
                pickerTarget = null
            },
            onDismiss = { pickerTarget = null },
        )
    }
}

@Composable
private fun RowScope.TimeField(
    label: String,
    minutes: Int,
    onClick: () -> Unit,
) {
    OutlinedButton(onClick = onClick, modifier = Modifier.weight(1f)) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = label, style = MaterialTheme.typography.labelMedium)
            Text(text = minutes.toTimeLabel(), style = MaterialTheme.typography.titleMedium)
        }
    }
}
