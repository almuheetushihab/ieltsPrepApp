package com.ieltsprep.app.domain.usecase.task

import com.ieltsprep.app.domain.model.DailyTask
import com.ieltsprep.app.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import java.time.Clock
import java.time.LocalDate
import javax.inject.Inject

class GetTodayTasksUseCase @Inject constructor(
    private val taskRepository: TaskRepository,
    private val clock: Clock,
) {
    operator fun invoke(): Flow<List<DailyTask>> =
        taskRepository.observeTodayTasks(LocalDate.now(clock))
}
