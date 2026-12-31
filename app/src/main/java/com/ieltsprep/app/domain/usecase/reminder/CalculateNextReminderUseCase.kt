package com.ieltsprep.app.domain.usecase.reminder

import com.ieltsprep.app.domain.model.ReminderTrigger
import com.ieltsprep.app.domain.model.RoutineTask
import com.ieltsprep.app.domain.util.DayTypeResolver
import java.time.DayOfWeek
import java.time.LocalDateTime
import java.time.LocalTime
import javax.inject.Inject

/**
 * Finds the first task time after [now], looking up to [lookAheadDays] days ahead.
 * Tasks at the same minute are grouped into one trigger.
 */
class CalculateNextReminderUseCase @Inject constructor() {

    operator fun invoke(
        now: LocalDateTime,
        routine: List<RoutineTask>,
        classDays: Set<DayOfWeek>,
        lookAheadDays: Int = 7,
    ): ReminderTrigger? {
        for (offset in 0..lookAheadDays) {
            val date = now.toLocalDate().plusDays(offset.toLong())
            val dayType = DayTypeResolver.resolve(date, classDays)

            val upcoming = routine
                .filter { it.dayType == dayType }
                .filter { task -> LocalDateTime.of(date, task.time()).isAfter(now) }
                .sortedBy { it.timeOfDayMinutes }

            val first = upcoming.firstOrNull() ?: continue
            val sameTime = upcoming.filter { it.timeOfDayMinutes == first.timeOfDayMinutes }
            return ReminderTrigger(
                at = LocalDateTime.of(date, first.time()),
                taskIds = sameTime.map { it.id },
            )
        }
        return null
    }

    private fun RoutineTask.time(): LocalTime =
        LocalTime.of((timeOfDayMinutes / 60).coerceIn(0, 23), (timeOfDayMinutes % 60).coerceIn(0, 59))
}