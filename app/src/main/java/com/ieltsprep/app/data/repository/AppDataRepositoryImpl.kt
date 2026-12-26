package com.ieltsprep.app.data.repository

import android.content.Context
import com.ieltsprep.app.core.common.DispatcherProvider
import com.ieltsprep.app.data.local.dao.WordDao
import com.ieltsprep.app.data.local.seed.WordSeedDto
import com.ieltsprep.app.domain.repository.AppDataRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.withContext
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.json.Json
import javax.inject.Inject

class AppDataRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context,
    private val wordDao: WordDao,
    private val json: Json,
    private val dispatchers: DispatcherProvider,
) : AppDataRepository {

    override suspend fun initialize() {
        withContext(dispatchers.io) {
            if (wordDao.count() == 0) seedWords()
        }
    }

    private suspend fun seedWords() {
        val text = context.assets.open(WORD_SEED_PATH).bufferedReader().use { it.readText() }
        val seeds = json.decodeFromString(ListSerializer(WordSeedDto.serializer()), text)
        wordDao.insertAll(seeds.map { it.toEntity() })
    }

    private companion object {
        const val WORD_SEED_PATH = "seed/words_seed.json"
    }
}
