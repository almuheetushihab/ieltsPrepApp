package com.ieltsprep.app.ui.screens.taskdetail.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.ieltsprep.app.ui.components.PlaceholderContent
import com.ieltsprep.app.ui.screens.taskdetail.TaskDetailUiState

/** Main content of the screen. Split it into smaller components in this folder. */
@Composable
internal fun TaskDetailBody(
    state: TaskDetailUiState,
    modifier: Modifier = Modifier,
) {
    // TODO: replace the placeholder with the real UI
    PlaceholderContent(title = "Task", modifier = modifier)
}
