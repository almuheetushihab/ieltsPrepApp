package com.ieltsprep.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Upsert
import com.ieltsprep.app.data.local.entity.AttemptEntity
import com.ieltsprep.app.data.local.entity.ListeningTestEntity
import com.ieltsprep.app.data.local.entity.QuestionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TestDao {
    @Query("SELECT * FROM listening_test ORDER BY id")
    fun observeListeningTests(): Flow<List<ListeningTestEntity>>

    @Upsert
    suspend fun upsertListeningTests(tests: List<ListeningTestEntity>)

    @Query("SELECT * FROM question WHERE testId = :testId ORDER BY section, id")
    suspend fun getQuestions(testId: Long): List<QuestionEntity>

    @Upsert
    suspend fun upsertQuestions(questions: List<QuestionEntity>)

    @Insert
    suspend fun insertAttempt(attempt: AttemptEntity): Long

    @Query("SELECT * FROM attempt ORDER BY startedAtMillis DESC")
    fun observeAttempts(): Flow<List<AttemptEntity>>
}
