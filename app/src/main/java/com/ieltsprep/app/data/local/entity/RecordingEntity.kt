package com.ieltsprep.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "recording")
data class RecordingEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val topicId: Long?,
    val filePath: String,
    val createdAtMillis: Long,
    val durationSec: Int,
    val selfRating: Int? = null,
)
