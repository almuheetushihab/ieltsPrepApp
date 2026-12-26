package com.ieltsprep.app.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Headphones
import androidx.compose.material.icons.outlined.Mic
import androidx.compose.material.icons.outlined.RecordVoiceOver
import androidx.compose.material.icons.outlined.Spellcheck
import androidx.compose.material.icons.outlined.Translate
import androidx.compose.ui.graphics.vector.ImageVector
import com.ieltsprep.app.domain.model.TaskType

/** UI mapping for the domain TaskType, shared by Home, Task detail and Progress. */
val TaskType.icon: ImageVector
    get() = when (this) {
        TaskType.SHADOWING -> Icons.Outlined.RecordVoiceOver
        TaskType.VOCABULARY -> Icons.Outlined.Translate
        TaskType.GRAMMAR -> Icons.Outlined.Spellcheck
        TaskType.SPEAKING -> Icons.Outlined.Mic
        TaskType.LISTENING -> Icons.Outlined.Headphones
        TaskType.READING -> Icons.Outlined.AutoStories
        TaskType.WRITING -> Icons.Outlined.Edit
    }
