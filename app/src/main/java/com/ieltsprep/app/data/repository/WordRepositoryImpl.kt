package com.ieltsprep.app.data.repository

import com.ieltsprep.app.data.local.dao.WordDao
import com.ieltsprep.app.data.local.entity.DailyWordSetEntity
import com.ieltsprep.app.data.local.entity.WordProgressEntity
import com.ieltsprep.app.data.mapper.toDomain
import com.ieltsprep.app.domain.model.Word
import com.ieltsprep.app.domain.model.WordStatus
import com.ieltsprep.app.domain.repository.WordRepository
import com.ieltsprep.app.domain.util.SpacedRepetition
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import javax.inject.Inject
import kotlin.math.ceil

class WordRepositoryImpl @Inject constructor(
    private val wordDao: WordDao,
) : WordRepository {

    override fun observeAllWords(): Flow<List<Word>> =
        wordDao.observeAll().map { list -> list.map { it.toDomain() } }

    override fun observeDailyWords(date: LocalDate): Flow<List<Word>> =
        wordDao.observeDailySet(date.toEpochDay()).map { set ->
            if (set == null) {
                emptyList()
            } else {
                val byId = wordDao.getByIds(set.wordIds).associateBy { it.id }
                set.wordIds.mapNotNull { byId[it]?.toDomain() }
            }
        }

    override suspend fun getWord(id: Long): Word? = wordDao.getById(id)?.toDomain()

    /**
     * About 30 percent of the set is due reviews, the rest is new words.
     * New words get a progress row right away, so they never repeat as "new".
     */
    override suspend fun generateDailyWordsIfNeeded(date: LocalDate, count: Int) {
        val epochDay = date.toEpochDay()
        if (wordDao.getDailySet(epochDay) != null) return

        val reviewTarget = count - ceil(count * NEW_WORD_RATIO).toInt()
        val dueWords = wordDao.getDueWords(epochDay, reviewTarget)
        val newWords = wordDao.getNewWords(count - dueWords.size)

        val ids = (dueWords + newWords).map { it.id }.distinct()
        if (ids.isEmpty()) return

        wordDao.upsertProgress(
            newWords.map {
                WordProgressEntity(
                    wordId = it.id,
                    status = WordStatus.LEARNING.name,
                    favourite = false,
                    nextReviewEpochDay = epochDay + SpacedRepetition.nextIntervalDays(1),
                    reviewCount = 0,
                    userNote = null,
                )
            },
        )
        wordDao.upsertDailySet(DailyWordSetEntity(dateEpochDay = epochDay, wordIds = ids))
    }

    override suspend fun reviewWord(wordId: Long, remembered: Boolean, today: LocalDate) {
        val todayEpoch = today.toEpochDay()
        val current = wordDao.getProgress(wordId) ?: WordProgressEntity(
            wordId = wordId,
            status = WordStatus.NEW.name,
            favourite = false,
            nextReviewEpochDay = todayEpoch,
            reviewCount = 0,
            userNote = null,
        )
        val updated = if (remembered) {
            val reviews = current.reviewCount + 1
            current.copy(
                reviewCount = reviews,
                status = if (SpacedRepetition.isMastered(reviews)) WordStatus.KNOWN.name else WordStatus.LEARNING.name,
                nextReviewEpochDay = todayEpoch + SpacedRepetition.nextIntervalDays(reviews),
            )
        } else {
            current.copy(
                reviewCount = 0,
                status = WordStatus.DIFFICULT.name,
                nextReviewEpochDay = todayEpoch + SpacedRepetition.nextIntervalDays(1),
            )
        }
        wordDao.upsertProgress(listOf(updated))
    }

    private companion object {
        const val NEW_WORD_RATIO = 0.7
    }
}
