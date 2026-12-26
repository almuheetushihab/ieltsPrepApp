package com.ieltsprep.app.domain.usecase.word

import com.ieltsprep.app.domain.repository.UserRepository
import com.ieltsprep.app.domain.repository.WordRepository
import kotlinx.coroutines.flow.first
import java.time.Clock
import java.time.LocalDate
import javax.inject.Inject

/** Makes sure today has a word set. Safe to call many times a day. */
class GenerateDailyWordsUseCase @Inject constructor(
    private val wordRepository: WordRepository,
    private val userRepository: UserRepository,
    private val clock: Clock,
) {
    suspend operator fun invoke() {
        val count = userRepository.observePreferences().first().dailyWordCount
        wordRepository.generateDailyWordsIfNeeded(LocalDate.now(clock), count)
    }
}
