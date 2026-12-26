package com.ieltsprep.app.domain.usecase.user

import com.ieltsprep.app.domain.repository.UserRepository
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class IsOnboardingCompletedUseCase @Inject constructor(private val userRepository: UserRepository) {
    suspend operator fun invoke(): Boolean = userRepository.observePreferences().first().onboardingCompleted
}
