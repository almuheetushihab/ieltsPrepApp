package com.ieltsprep.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "word")
data class WordEntity(
    @PrimaryKey val id: Long,
    val word: String,
    val partOfSpeech: String,
    val meaningEn: String,
    val meaningBn: String,
    val ipa: String,
    val audioUrl: String?,
    val examples: List<String>,
    val synonyms: List<String>,
    val antonyms: List<String>,
    val topic: String,
    val level: Int,
)
