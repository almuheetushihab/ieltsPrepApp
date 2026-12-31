package com.ieltsprep.app.ui.screens.onboarding.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import com.ieltsprep.app.R
import com.ieltsprep.app.domain.model.ExamType
import com.ieltsprep.app.ui.theme.Spacing
import java.util.Locale

/** Band 5.0 to 9.0 in steps of 0.5. */
private val BandOptions = (10..18).map { it / 2.0 }

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
internal fun ProfileStep(
    name: String,
    targetBand: Double,
    examType: ExamType,
    onNameChange: (String) -> Unit,
    onTargetBandChange: (Double) -> Unit,
    onExamTypeChange: (ExamType) -> Unit,
    modifier: Modifier = Modifier,
) {
    OnboardingStepLayout(
        title = stringResource(R.string.onboarding_profile_title),
        subtitle = stringResource(R.string.onboarding_profile_subtitle),
        modifier = modifier,
    ) {
        OutlinedTextField(
            value = name,
            onValueChange = onNameChange,
            modifier = Modifier.fillMaxWidth(),
            label = { Text(stringResource(R.string.onboarding_name_label)) },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Words,
                imeAction = ImeAction.Done,
            ),
        )

        OnboardingSectionLabel(stringResource(R.string.onboarding_target_band))
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(Spacing.sm),
            verticalArrangement = Arrangement.spacedBy(Spacing.sm),
        ) {
            BandOptions.forEach { band ->
                FilterChip(
                    selected = band == targetBand,
                    onClick = { onTargetBandChange(band) },
                    label = { Text(String.format(Locale.US, "%.1f", band)) },
                )
            }
        }

        OnboardingSectionLabel(stringResource(R.string.onboarding_exam_type))
        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
            ExamType.entries.forEachIndexed { index, type ->
                SegmentedButton(
                    selected = type == examType,
                    onClick = { onExamTypeChange(type) },
                    shape = SegmentedButtonDefaults.itemShape(index = index, count = ExamType.entries.size),
                    label = { Text(stringResource(type.labelRes())) },
                )
            }
        }
    }
}

private fun ExamType.labelRes(): Int = when (this) {
    ExamType.ACADEMIC -> R.string.exam_type_academic
    ExamType.GENERAL -> R.string.exam_type_general
}
