package com.ieltsprep.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Upsert
import com.ieltsprep.app.data.local.entity.RoutineTaskEntity
import com.ieltsprep.app.data.local.entity.TaskCompletionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RoutineDao {
    @Query("SELECT * FROM routine_task WHERE isActive = 1 ORDER BY timeOfDayMinutes, sortOrder")
    fun observeActiveTasks(): Flow<List<RoutineTaskEntity>>

    @Query("SELECT * FROM routine_task WHERE isActive = 1 ORDER BY timeOfDayMinutes, sortOrder")
    suspend fun getActiveTasks(): List<RoutineTaskEntity>

    @Query("SELECT COUNT(*) FROM routine_task")
    suspend fun countTasks(): Int

    @Insert
    suspend fun insertTasks(tasks: List<RoutineTaskEntity>)

    @Upsert
    suspend fun upsertTask(task: RoutineTaskEntity)

    @Query("DELETE FROM routine_task WHERE id = :id")
    suspend fun deleteTask(id: Long)

    @Query("SELECT * FROM task_completion WHERE dateEpochDay = :epochDay")
    fun observeCompletions(epochDay: Long): Flow<List<TaskCompletionEntity>>

    @Query("SELECT * FROM task_completion WHERE done = 1")
    fun observeAllDoneCompletions(): Flow<List<TaskCompletionEntity>>

    @Upsert
    suspend fun upsertCompletion(completion: TaskCompletionEntity)
}
