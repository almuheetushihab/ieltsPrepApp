package com.ieltsprep.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Upsert
import com.ieltsprep.app.data.local.entity.RecordingEntity
import com.ieltsprep.app.data.local.entity.SpeakingTopicEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SpeakingDao {
    @Query("SELECT * FROM speaking_topic WHERE part = :part ORDER BY topic COLLATE NOCASE")
    fun observeTopics(part: Int): Flow<List<SpeakingTopicEntity>>

    /** Picks an unseen topic first. Falls back to any topic when all were seen. */
    @Query("SELECT * FROM speaking_topic WHERE part = :part AND seen = 0 ORDER BY RANDOM() LIMIT 1")
    suspend fun randomUnseenTopic(part: Int): SpeakingTopicEntity?

    @Query("SELECT * FROM speaking_topic WHERE part = :part ORDER BY RANDOM() LIMIT 1")
    suspend fun randomTopic(part: Int): SpeakingTopicEntity?

    @Upsert
    suspend fun upsertTopics(topics: List<SpeakingTopicEntity>)

    @Query("UPDATE speaking_topic SET seen = 1 WHERE id = :id")
    suspend fun markSeen(id: Long)

    @Query("SELECT * FROM recording ORDER BY createdAtMillis DESC")
    fun observeRecordings(): Flow<List<RecordingEntity>>

    @Insert
    suspend fun insertRecording(recording: RecordingEntity): Long

    @Query("DELETE FROM recording WHERE id = :id")
    suspend fun deleteRecording(id: Long)
}
