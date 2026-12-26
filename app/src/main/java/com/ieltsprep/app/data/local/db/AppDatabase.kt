package com.ieltsprep.app.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.ieltsprep.app.data.local.dao.ProgressDao
import com.ieltsprep.app.data.local.dao.ResourceDao
import com.ieltsprep.app.data.local.dao.RoutineDao
import com.ieltsprep.app.data.local.dao.SpeakingDao
import com.ieltsprep.app.data.local.dao.TestDao
import com.ieltsprep.app.data.local.dao.UserProfileDao
import com.ieltsprep.app.data.local.dao.WordDao
import com.ieltsprep.app.data.local.entity.AchievementEntity
import com.ieltsprep.app.data.local.entity.AttemptEntity
import com.ieltsprep.app.data.local.entity.DailyWordSetEntity
import com.ieltsprep.app.data.local.entity.ListeningTestEntity
import com.ieltsprep.app.data.local.entity.QuestionEntity
import com.ieltsprep.app.data.local.entity.RecordingEntity
import com.ieltsprep.app.data.local.entity.ResourceEntity
import com.ieltsprep.app.data.local.entity.RoutineTaskEntity
import com.ieltsprep.app.data.local.entity.SpeakingTopicEntity
import com.ieltsprep.app.data.local.entity.TaskCompletionEntity
import com.ieltsprep.app.data.local.entity.UserProfileEntity
import com.ieltsprep.app.data.local.entity.VideoEntity
import com.ieltsprep.app.data.local.entity.WordEntity
import com.ieltsprep.app.data.local.entity.WordProgressEntity
import com.ieltsprep.app.data.local.entity.WritingEntryEntity

@Database(
    entities = [
        UserProfileEntity::class,
        RoutineTaskEntity::class,
        TaskCompletionEntity::class,
        WordEntity::class,
        WordProgressEntity::class,
        DailyWordSetEntity::class,
        ResourceEntity::class,
        SpeakingTopicEntity::class,
        RecordingEntity::class,
        ListeningTestEntity::class,
        QuestionEntity::class,
        AttemptEntity::class,
        VideoEntity::class,
        WritingEntryEntity::class,
        AchievementEntity::class,
    ],
    version = 1,
    exportSchema = true,
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userProfileDao(): UserProfileDao
    abstract fun routineDao(): RoutineDao
    abstract fun wordDao(): WordDao
    abstract fun resourceDao(): ResourceDao
    abstract fun speakingDao(): SpeakingDao
    abstract fun testDao(): TestDao
    abstract fun progressDao(): ProgressDao

    companion object {
        const val NAME = "ielts_prep.db"
    }
}
