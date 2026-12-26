package com.ieltsprep.app.data.local.entity

import androidx.room.Entity

@Entity(tableName = "task_completion", primaryKeys = ["taskId", "dateEpochDay"])
data class TaskCompletionEntity(
    val taskId: Long,
    val dateEpochDay: Long,
    val done: Boolean,
    val minutesSpent: Int = 0,
)
