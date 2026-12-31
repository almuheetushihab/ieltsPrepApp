package com.ieltsprep.app.domain.usecase.reminder

import com.ieltsprep.app.domain.repository.UserRepository
import javax.inject.Inject

/** For the Settings screen. */
class SetRemindersEnabledUseCase @Inject constructor(
    private val userRepository: UserRepository,
    private val scheduleNextReminder: ScheduleNextReminderUseCase,
) {
    suspend operator fun invoke(enabled: Boolean) {
        userRepository.setRemindersEnabled(enabled)
        scheduleNextReminder()
    }
}