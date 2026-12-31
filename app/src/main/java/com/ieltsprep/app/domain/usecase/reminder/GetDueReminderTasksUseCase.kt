package com.ieltsprep.app.domain.usecase.reminder

import com.ieltsprep.app.domain.model.DailyTask
import com.ieltsprep.app.domain.repository.TaskRepository
import kotlinx.coroutines.flow.first
import java.time.Clock
import java.time.LocalDate
import javax.inject.Inject

/** Tasks among [taskIds] that are not done yet today. Done tasks get no reminder. */
class GetDueReminderTasksUseCase @Inject constructor(
    private val taskRepository: TaskRepository,
    private val clock: Clock,
) {
    suspend operator fun invoke(taskIds: Set<Long>): List<DailyTask> =
        taskRepository.observeTodayTasks(LocalDate.now(clock)).first()
            .filter { it.id in taskIds && !it.isDone }
}