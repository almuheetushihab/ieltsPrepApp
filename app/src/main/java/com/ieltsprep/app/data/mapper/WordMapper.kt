package com.ieltsprep.app.data.mapper

import com.ieltsprep.app.data.local.entity.WordEntity
import com.ieltsprep.app.domain.model.Word

fun WordEntity.toDomain() = Word(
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
