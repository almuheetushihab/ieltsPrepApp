package com.ieltsprep.app.domain.repository

import com.ieltsprep.app.domain.model.DailyTask
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

interface TaskRepository {
    fun observeTodayTasks(date: LocalDate): Flow<List<DailyTask>>
    fun observeFullyCompletedDates(): Flow<Set<LocalDate>>
    suspend fun setTaskDone(taskId: Long, date: LocalDate, done: Boolean)
    suspend fun seedDefaultRoutine(classEndMinutes: Int)
}
