package com.ieltsprep.app.data.local.seed

import com.ieltsprep.app.data.local.entity.RoutineTaskEntity
import com.ieltsprep.app.domain.model.DayType
import com.ieltsprep.app.domain.model.TaskType

/** The starter routine from the plan: light on class days, full on free days. */
object DefaultRoutine {

    /** [classEndMinutes] places the class day revision half an hour after class. */
    fun tasks(classEndMinutes: Int = 20 * 60 + 30): List<RoutineTaskEntity> = listOf(
        // Class day (light)
        task("Shadowing", TaskType.SHADOWING, 20, 8 * 60, DayType.CLASS_DAY, 0),
        task(
            "Vocabulary revision",
            TaskType.VOCABULARY,
            10,
            (classEndMinutes + 30).coerceAtMost(23 * 60),
            DayType.CLASS_DAY,
            1,
        ),
        // Free day (full)
        task("Shadowing", TaskType.SHADOWING, 20, 8 * 60, DayType.FREE_DAY, 0),
        task("Listening practice", TaskType.LISTENING, 30, 11 * 60, DayType.FREE_DAY, 1),
        task("Grammar and writing", TaskType.GRAMMAR, 60, 14 * 60, DayType.FREE_DAY, 2),
        task("Speaking practice", TaskType.SPEAKING, 30, 18 * 60, DayType.FREE_DAY, 3),
        task("New vocabulary", TaskType.VOCABULARY, 10, 22 * 60, DayType.FREE_DAY, 4),
    )

    private fun task(
        title: String,
        type: TaskType,
        durationMin: Int,
        timeOfDayMinutes: Int,
        dayType: DayType,
        sortOrder: Int,
    ) = RoutineTaskEntity(
        title = title,
        type = type.name,
        durationMin = durationMin,
        timeOfDayMinutes = timeOfDayMinutes,
        dayType = dayType.name,
        sortOrder = sortOrder,
    )
}
