package com.ieltsprep.app.data.mapper

import com.ieltsprep.app.data.local.entity.RoutineTaskEntity
import com.ieltsprep.app.domain.model.DailyTask
import com.ieltsprep.app.domain.model.TaskType

fun RoutineTaskEntity.toDomain(isDone: Boolean) = DailyTask(
    id = id,
    title = title,
    type = TaskType.valueOf(type),
    durationMin = durationMin,
    timeOfDayMinutes = timeOfDayMinutes,
    isDone = isDone,
)
