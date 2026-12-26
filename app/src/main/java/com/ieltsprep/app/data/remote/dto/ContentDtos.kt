package com.ieltsprep.app.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class ContentVersionDto(
    val words: Int = 0,
    val resources: Int = 0,
    val speaking: Int = 0,
    val listening: Int = 0,
    val videos: Int = 0,
)

@Serializable
data class WordDto(
    val id: Long,
    val word: String,
    val partOfSpeech: String,
    val meaningEn: String,
    val meaningBn: String,
    val ipa: String = "",
    val audioUrl: String? = null,
    val examples: List<String> = emptyList(),
    val synonyms: List<String> = emptyList(),
    val antonyms: List<String> = emptyList(),
    val topic: String = "General",
    val level: Int = 6,
)

@Serializable
data class ResourceDto(
    val id: Long,
    val title: String,
    val author: String = "",
    val category: String,
    val level: String = "",
    val fileUrl: String,
    val sizeMb: Double = 0.0,
    val licence: String = "",
    val source: String = "",
    val version: Int = 1,
)

@Serializable
data class FeedbackRequest(val rating: Int, val message: String, val appVersion: String)
