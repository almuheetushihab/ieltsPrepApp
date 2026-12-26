package com.ieltsprep.app.data.local.seed

import com.ieltsprep.app.data.local.entity.WordEntity
import kotlinx.serialization.Serializable

/** One row of assets/seed/words_seed.json. */
@Serializable
data class WordSeedDto(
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
) {
    fun toEntity() = WordEntity(
        id = id,
        word = word,
        partOfSpeech = partOfSpeech,
        meaningEn = meaningEn,
        meaningBn = meaningBn,
        ipa = ipa,
        audioUrl = audioUrl,
        examples = examples,
        synonyms = synonyms,
        antonyms = antonyms,
        topic = topic,
        level = level,
    )
}
