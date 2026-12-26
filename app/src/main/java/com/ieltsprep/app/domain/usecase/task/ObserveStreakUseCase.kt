package com.ieltsprep.app.domain.usecase.task

import com.ieltsprep.app.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.Clock
import java.time.LocalDate
import javax.inject.Inject

class ObserveStreakUseCase @Inject constructor(
    private val taskRepository: TaskRepository,
    private val calculateStreak: CalculateStreakUseCase,
    private val clock: Clock,
) {
    operator fun invoke(): Flow<Int> =
        taskRepository.observeFullyCompletedDates()
            .map { dates -> calculateStreak(dates, LocalDate.now(clock)) }
}
