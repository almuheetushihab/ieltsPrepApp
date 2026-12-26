package com.ieltsprep.app.domain.usecase.task

import java.time.LocalDate
import java.time.temporal.IsoFields
import javax.inject.Inject

/**
 * Counts consecutive fully completed days up to today.
 * Today does not break the streak while it is still in progress.
 * Each ISO week forgives [graceDaysPerWeek] missed days.
 */
class CalculateStreakUseCase @Inject constructor() {

    operator fun invoke(
        completedDates: Set<LocalDate>,
        today: LocalDate,
        graceDaysPerWeek: Int = 1,
    ): Int {
        val earliest = completedDates.minOrNull() ?: return 0
        var streak = 0
        var cursor = if (today in completedDates) today else today.minusDays(1)
        val missesByWeek = mutableMapOf<Pair<Int, Int>, Int>()

        while (!cursor.isBefore(earliest)) {
            if (cursor in completedDates) {
                streak++
            } else {
                val weekKey = cursor.get(IsoFields.WEEK_BASED_YEAR) to cursor.get(IsoFields.WEEK_OF_WEEK_BASED_YEAR)
                val used = missesByWeek.getOrDefault(weekKey, 0)
                if (used >= graceDaysPerWeek) break
                missesByWeek[weekKey] = used + 1
            }
            cursor = cursor.minusDays(1)
        }
        return streak
    }
}
