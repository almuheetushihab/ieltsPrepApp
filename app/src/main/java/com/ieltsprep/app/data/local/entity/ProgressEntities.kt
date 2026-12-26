package com.ieltsprep.app.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "writing_entry")
data class WritingEntryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val promptId: Long,
    val text: String,
    val wordCount: Int,
    val createdAtMillis: Long,
)

@Entity(tableName = "achievement", indices = [Index(value = ["code"], unique = true)])
data class AchievementEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val code: String,
    val unlockedAtMillis: Long,
)
