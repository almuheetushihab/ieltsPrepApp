package com.ieltsprep.app.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "listening_test")
data class ListeningTestEntity(
    @PrimaryKey val id: Long,
    val title: String,
    val audioUrl: String,
    val transcript: String,
    val sectionCount: Int,
)

@Entity(tableName = "question", indices = [Index("testId")])
data class QuestionEntity(
    @PrimaryKey val id: Long,
    val testId: Long,
    val type: String,
    val text: String,
    val options: List<String>,
    val answer: String,
    val section: Int,
)

@Entity(tableName = "attempt")
data class AttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val testId: Long,
    /** listening, reading, writing or speaking. */
    val skill: String,
    val score: Double,
    val band: Double,
    val startedAtMillis: Long,
    val durationSec: Int,
)
