package com.ieltsprep.app.domain.repository

/** First launch work such as loading the bundled word list. */
interface AppDataRepository {
    suspend fun initialize()
}
