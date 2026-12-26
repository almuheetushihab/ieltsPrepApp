package com.ieltsprep.app.domain.repository

import com.ieltsprep.app.domain.model.Word
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

interface WordRepository {
    fun observeAllWords(): Flow<List<Word>>
    fun observeDailyWords(date: LocalDate): Flow<List<Word>>
    suspend fun getWord(id: Long): Word?
    suspend fun generateDailyWordsIfNeeded(date: LocalDate, count: Int)
    suspend fun reviewWord(wordId: Long, remembered: Boolean, today: LocalDate)
}
