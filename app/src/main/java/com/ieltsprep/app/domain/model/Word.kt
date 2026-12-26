package com.ieltsprep.app.domain.model

enum class WordStatus { NEW, LEARNING, KNOWN, DIFFICULT }

data class Word(
    val id: Long,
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
