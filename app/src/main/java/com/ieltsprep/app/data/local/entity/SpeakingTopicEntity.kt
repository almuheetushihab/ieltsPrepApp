package com.ieltsprep.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "speaking_topic")
data class SpeakingTopicEntity(
    @PrimaryKey val id: Long,
    /** IELTS speaking part: 1, 2 or 3. */
    val part: Int,
    val topic: String,
    val question: String,
    val seen: Boolean = false,
)
