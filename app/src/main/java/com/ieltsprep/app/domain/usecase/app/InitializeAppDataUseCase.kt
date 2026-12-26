package com.ieltsprep.app.domain.usecase.app

import com.ieltsprep.app.domain.repository.AppDataRepository
import javax.inject.Inject

class InitializeAppDataUseCase @Inject constructor(private val appDataRepository: AppDataRepository) {
    suspend operator fun invoke() = appDataRepository.initialize()
}
