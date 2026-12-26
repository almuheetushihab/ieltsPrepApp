package com.ieltsprep.app.ui.screens.home.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import com.ieltsprep.app.R
import com.ieltsprep.app.domain.model.Word
import com.ieltsprep.app.ui.components.AppCard
import com.ieltsprep.app.ui.theme.Spacing

@Composable
internal fun WordOfDayCard(
    word: Word,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    AppCard(modifier = modifier.fillMaxWidth(), onClick = onClick) {
        Column(
            modifier = Modifier.padding(Spacing.md),
            verticalArrangement = Arrangement.spacedBy(Spacing.xs),
        ) {
            Text(
                text = stringResource(R.string.word_of_the_day),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
            )
            Text(text = word.word, style = MaterialTheme.typography.headlineMedium)
            Text(
                text = "${word.partOfSpeech}  ${word.ipa}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Text(text = word.meaningEn, style = MaterialTheme.typography.bodyLarge)
            Text(text = word.meaningBn, style = MaterialTheme.typography.bodyLarge)
            word.examples.firstOrNull()?.let { example ->
                Text(
                    text = example,
                    style = MaterialTheme.typography.bodyMedium,
                    fontStyle = FontStyle.Italic,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}
