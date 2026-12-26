package com.ieltsprep.app.ui.screens.onboarding.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import com.ieltsprep.app.R
import com.ieltsprep.app.ui.components.AppDatePickerDialog
import com.ieltsprep.app.ui.theme.Spacing
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle

@Composable
internal fun ExamDateStep(
    examDate: LocalDate?,
    examDateNotBooked: Boolean,
    minDate: LocalDate,
    onExamDateSelected: (LocalDate) -> Unit,
    onNotBookedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    var showPicker by remember { mutableStateOf(false) }

    OnboardingStepLayout(
        title = stringResource(R.string.onboarding_exam_date_title),
        subtitle = stringResource(R.string.onboarding_exam_date_subtitle),
        modifier = modifier,
    ) {
        OutlinedButton(
            onClick = { showPicker = true },
            enabled = !examDateNotBooked,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Icon(imageVector = Icons.Outlined.CalendarMonth, contentDescription = null)
            Text(
                text = examDate?.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM))
                    ?: stringResource(R.string.onboarding_exam_date_pick),
                modifier = Modifier.padding(start = Spacing.sm),
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .toggleable(
                    value = examDateNotBooked,
                    onValueChange = onNotBookedChange,
                    role = Role.Checkbox,
                ),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Checkbox(checked = examDateNotBooked, onCheckedChange = null)
            Text(
                text = stringResource(R.string.onboarding_exam_not_booked),
                modifier = Modifier.padding(start = Spacing.sm),
            )
        }
    }

    if (showPicker) {
        AppDatePickerDialog(
            initialDate = examDate,
            minDate = minDate,
            onConfirm = {
                onExamDateSelected(it)
                showPicker = false
            },
            onDismiss = { showPicker = false },
        )
    }
}
