package com.ieltsprep.app.domain.usecase.user

import com.ieltsprep.app.domain.model.UserProfile
import com.ieltsprep.app.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveUserProfileUseCase @Inject constructor(private val userRepository: UserRepository) {
    operator fun invoke(): Flow<UserProfile> = userRepository.observeProfile()
}
