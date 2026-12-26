package com.ieltsprep.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "word_progress")
data class WordProgressEntity(
    @PrimaryKey val wordId: Long,
    /** WordStatus name. */
    val status: String,
    val favourite: Boolean,
    val nextReviewEpochDay: Long,
    val reviewCount: Int,
    val userNote: String?,
)
