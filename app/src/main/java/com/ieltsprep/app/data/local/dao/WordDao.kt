package com.ieltsprep.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Upsert
import com.ieltsprep.app.data.local.entity.DailyWordSetEntity
import com.ieltsprep.app.data.local.entity.WordEntity
import com.ieltsprep.app.data.local.entity.WordProgressEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WordDao {
    @Query("SELECT COUNT(*) FROM word")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(words: List<WordEntity>)

    @Query("SELECT * FROM word ORDER BY word COLLATE NOCASE")
    fun observeAll(): Flow<List<WordEntity>>

    @Query("SELECT * FROM word WHERE word LIKE '%' || :query || '%' ORDER BY word COLLATE NOCASE")
    fun search(query: String): Flow<List<WordEntity>>

    @Query("SELECT * FROM word WHERE id = :id")
    suspend fun getById(id: Long): WordEntity?

    @Query("SELECT * FROM word WHERE id IN (:ids)")
    suspend fun getByIds(ids: List<Long>): List<WordEntity>

    /** Words never shown before, easiest level first. */
    @Query(
        "SELECT w.* FROM word w LEFT JOIN word_progress p ON p.wordId = w.id " +
            "WHERE p.wordId IS NULL ORDER BY w.level, w.id LIMIT :limit"
    )
    suspend fun getNewWords(limit: Int): List<WordEntity>

    /** Words whose review date has come and are not mastered yet. */
    @Query(
        "SELECT w.* FROM word w INNER JOIN word_progress p ON p.wordId = w.id " +
            "WHERE p.status != 'KNOWN' AND p.nextReviewEpochDay <= :epochDay " +
            "ORDER BY p.nextReviewEpochDay LIMIT :limit"
    )
    suspend fun getDueWords(epochDay: Long, limit: Int): List<WordEntity>

    @Query("SELECT * FROM word_progress WHERE wordId = :wordId")
    suspend fun getProgress(wordId: Long): WordProgressEntity?

    @Upsert
    suspend fun upsertProgress(progress: List<WordProgressEntity>)

    @Query("SELECT * FROM daily_word_set WHERE dateEpochDay = :epochDay")
    suspend fun getDailySet(epochDay: Long): DailyWordSetEntity?

    @Query("SELECT * FROM daily_word_set WHERE dateEpochDay = :epochDay")
    fun observeDailySet(epochDay: Long): Flow<DailyWordSetEntity?>

    @Upsert
    suspend fun upsertDailySet(set: DailyWordSetEntity)
}
