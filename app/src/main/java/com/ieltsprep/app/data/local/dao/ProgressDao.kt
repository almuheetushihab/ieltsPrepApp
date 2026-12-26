package com.ieltsprep.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Upsert
import com.ieltsprep.app.data.local.entity.AchievementEntity
import com.ieltsprep.app.data.local.entity.WritingEntryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProgressDao {
    @Upsert
    suspend fun upsertWritingEntry(entry: WritingEntryEntity): Long

    @Query("SELECT * FROM writing_entry ORDER BY createdAtMillis DESC")
    fun observeWritingEntries(): Flow<List<WritingEntryEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun unlockAchievement(achievement: AchievementEntity)

    @Query("SELECT * FROM achievement ORDER BY unlockedAtMillis DESC")
    fun observeAchievements(): Flow<List<AchievementEntity>>
}
