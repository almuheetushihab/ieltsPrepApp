package com.ieltsprep.app.domain.model

data class RoutineTask(
    val id: Long,
    val title: String,
    val type: TaskType,
    val durationMin: Int,
    val timeOfDayMinutes: Int,
    val dayType: DayType,
)