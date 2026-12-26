package com.ieltsprep.app.domain.usecase.task

import com.ieltsprep.app.domain.repository.TaskRepository
import java.time.Clock
import java.time.LocalDate
import javax.inject.Inject

class ToggleTaskUseCase @Inject constructor(
    private val taskRepository: TaskRepository,
    private val clock: Clock,
) {
    suspend operator fun invoke(taskId: Long, done: Boolean) {
        taskRepository.setTaskDone(taskId, LocalDate.now(clock), done)
    }
}
