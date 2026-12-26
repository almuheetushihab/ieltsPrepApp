package com.ieltsprep.app.domain.usecase.user

import com.ieltsprep.app.domain.model.UserPreferences
import com.ieltsprep.app.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObservePreferencesUseCase @Inject constructor(private val userRepository: UserRepository) {
    operator fun invoke(): Flow<UserPreferences> = userRepository.observePreferences()
}
