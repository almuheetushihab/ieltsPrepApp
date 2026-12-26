package com.ieltsprep.app.domain.util

/** Review gaps in days: 1, 3, 7, 14 and 30. */
object SpacedRepetition {
    val intervalsDays = listOf(1, 3, 7, 14, 30)

    fun nextIntervalDays(successfulReviews: Int): Int =
        intervalsDays[(successfulReviews - 1).coerceIn(0, intervalsDays.lastIndex)]

    fun isMastered(successfulReviews: Int): Boolean = successfulReviews >= intervalsDays.size
}
