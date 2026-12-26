package com.ieltsprep.app.domain.usecase.task

import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDate

class CalculateStreakUseCaseTest {

    private val calculateStreak = CalculateStreakUseCase()

    // Saturday. ISO week: Mon 21 Dec to Sun 27 Dec 2026.
    private val today = LocalDate.of(2026, 12, 26)

    @Test
    fun `no completed days gives zero`() {
        assertEquals(0, calculateStreak(emptySet(), today))
    }

    @Test
    fun `consecutive days including today are counted`() {
        val dates = (0..4).map { today.minusDays(it.toLong()) }.toSet()
        assertEquals(5, calculateStreak(dates, today))
    }

    @Test
    fun `today still in progress does not break the streak`() {
        val dates = (1..3).map { today.minusDays(it.toLong()) }.toSet()
        assertEquals(3, calculateStreak(dates, today))
    }

    @Test
    fun `one missed day in a week is forgiven`() {
        // Done: Sat 26, Fri 25, Wed 23, Tue 22. Missed: Thu 24.
        val dates = setOf(26, 25, 23, 22).map { LocalDate.of(2026, 12, it) }.toSet()
        assertEquals(4, calculateStreak(dates, today))
    }

    @Test
    fun `two missed days in the same week break the streak`() {
        // Done: Sat 26, Wed 23, Tue 22. Missed: Fri 25 and Thu 24.
        val dates = setOf(26, 23, 22).map { LocalDate.of(2026, 12, it) }.toSet()
        assertEquals(1, calculateStreak(dates, today))
    }
}
