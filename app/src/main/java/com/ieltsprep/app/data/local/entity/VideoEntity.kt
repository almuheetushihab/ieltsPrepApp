package com.ieltsprep.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "video")
data class VideoEntity(
    @PrimaryKey val id: Long,
    val title: String,
    val url: String,
    val level: Int,
    val topic: String,
    val hasSubtitles: Boolean,
)
