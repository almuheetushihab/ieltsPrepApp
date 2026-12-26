package com.ieltsprep.app.domain.usecase.user

import com.ieltsprep.app.domain.model.UserProfile
import com.ieltsprep.app.domain.repository.TaskRepository
import com.ieltsprep.app.domain.repository.UserRepository
import javax.inject.Inject

class CompleteOnboardingUseCase @Inject constructor(
    private val userRepository: UserRepository,
    private val taskRepository: TaskRepository,
) {
    suspend operator fun invoke(profile: UserProfile = UserProfile.Default) {
        userRepository.saveProfile(profile)
        taskRepository.seedDefaultRoutine(profile.classEndMinutes)
        userRepository.setOnboardingCompleted(true)
    }
}
