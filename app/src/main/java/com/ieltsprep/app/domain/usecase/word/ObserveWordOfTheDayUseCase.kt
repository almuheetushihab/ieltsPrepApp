package com.ieltsprep.app.domain.usecase.word

import com.ieltsprep.app.domain.model.Word
import com.ieltsprep.app.domain.repository.WordRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.Clock
import java.time.LocalDate
import javax.inject.Inject

class ObserveWordOfTheDayUseCase @Inject constructor(
    private val wordRepository: WordRepository,
    private val clock: Clock,
) {
    operator fun invoke(): Flow<Word?> =
        wordRepository.observeDailyWords(LocalDate.now(clock)).map { it.firstOrNull() }
}
