package com.ieltsprep.app.data.repository


import com.ieltsprep.app.data.local.dao.RoutineDao
import com.ieltsprep.app.data.local.dao.UserProfileDao
import com.ieltsprep.app.data.local.entity.TaskCompletionEntity
import com.ieltsprep.app.data.local.seed.DefaultRoutine
import com.ieltsprep.app.data.mapper.toDomain
import com.ieltsprep.app.data.mapper.toRoutineTask
import com.ieltsprep.app.domain.model.DailyTask
import com.ieltsprep.app.domain.model.RoutineTask
import com.ieltsprep.app.domain.model.UserProfile
import com.ieltsprep.app.domain.repository.TaskRepository
import com.ieltsprep.app.domain.util.DayTypeResolver
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import java.time.LocalDate
import javax.inject.Inject

class TaskRepositoryImpl @Inject constructor(
    private val routineDao: RoutineDao,
    private val userProfileDao: UserProfileDao,
) : TaskRepository {

    override fun observeTodayTasks(date: LocalDate): Flow<List<DailyTask>> =
        combine(
            userProfileDao.observeProfile(),
            routineDao.observeActiveTasks(),
            routineDao.observeCompletions(date.toEpochDay()),
        ) { profile, tasks, completions ->
            val classDays = profile?.toDomain()?.classDays ?: UserProfile.Default.classDays
            val dayType = DayTypeResolver.resolve(date, classDays)
            val doneIds = completions.filter { it.done }.map { it.taskId }.toSet()
            tasks
                .filter { it.dayType == dayType.name }
                .map { it.toDomain(isDone = it.id in doneIds) }
        }

    override fun observeFullyCompletedDates(): Flow<Set<LocalDate>> =
        combine(
            userProfileDao.observeProfile(),
            routineDao.observeActiveTasks(),
            routineDao.observeAllDoneCompletions(),
        ) { profile, tasks, completions ->
            val classDays = profile?.toDomain()?.classDays ?: UserProfile.Default.classDays
            val taskIdsByDayType = tasks.groupBy({ it.dayType }, { it.id })
            completions
                .groupBy { it.dateEpochDay }
                .mapNotNull { (epochDay, items) ->
                    val date = LocalDate.ofEpochDay(epochDay)
                    val required = taskIdsByDayType[DayTypeResolver.resolve(date, classDays).name].orEmpty().toSet()
                    val done = items.map { it.taskId }.toSet()
                    if (required.isNotEmpty() && done.containsAll(required)) date else null
                }
                .toSet()
        }

    override suspend fun getActiveRoutine(): List<RoutineTask> =
        routineDao.getActiveTasks().map { it.toRoutineTask() }

    override suspend fun setTaskDone(taskId: Long, date: LocalDate, done: Boolean) {
        routineDao.upsertCompletion(
            TaskCompletionEntity(taskId = taskId, dateEpochDay = date.toEpochDay(), done = done),
        )
    }

    override suspend fun seedDefaultRoutine(classEndMinutes: Int) {
        if (routineDao.countTasks() == 0) routineDao.insertTasks(DefaultRoutine.tasks(classEndMinutes))
    }
}
