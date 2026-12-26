package com.ieltsprep.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "daily_word_set")
data class DailyWordSetEntity(
    @PrimaryKey val dateEpochDay: Long,
    val wordIds: List<Long>,
)
