package com.ieltsprep.app.ui.screens.home.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextDecoration
import com.ieltsprep.app.R
import com.ieltsprep.app.core.util.toTimeLabel
import com.ieltsprep.app.domain.model.DailyTask
import com.ieltsprep.app.ui.components.AppCard
import com.ieltsprep.app.ui.components.icon

@Composable
internal fun TaskItem(
    task: DailyTask,
    onCheckedChange: (Boolean) -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    AppCard(modifier = modifier.fillMaxWidth(), onClick = onClick) {
        ListItem(
            headlineContent = {
                Text(
                    text = task.title,
                    textDecoration = if (task.isDone) TextDecoration.LineThrough else TextDecoration.None,
                )
            },
            supportingContent = {
                Text(stringResource(R.string.task_meta_format, task.timeOfDayMinutes.toTimeLabel(), task.durationMin))
            },
            leadingContent = {
                Icon(
                    imageVector = task.type.icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                )
            },
            trailingContent = {
                Checkbox(checked = task.isDone, onCheckedChange = onCheckedChange)
            },
            colors = ListItemDefaults.colors(containerColor = Color.Transparent),
        )
    }
}
