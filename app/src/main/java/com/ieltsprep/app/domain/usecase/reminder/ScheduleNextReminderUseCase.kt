package com.ieltsprep.app.domain.usecase.reminder

import com.ieltsprep.app.domain.repository.TaskRepository
import com.ieltsprep.app.domain.repository.UserRepository
import com.ieltsprep.app.domain.scheduler.ReminderScheduler
import kotlinx.coroutines.flow.first
import java.time.Clock
import java.time.LocalDateTime
import javax.inject.Inject

/**
 * Sets the one pending reminder to the next task time.
 * Call it after anything that changes the routine, the class days or the reminder switch,
 * after every reminder, after a reboot and on app start.
 */
class ScheduleNextReminderUseCase @Inject constructor(
    private val taskRepository: TaskRepository,
    private val userRepository: UserRepository,
    private val calculateNextReminder: CalculateNextReminderUseCase,
    private val scheduler: ReminderScheduler,
    private val clock: Clock,
) {
    suspend operator fun invoke() {
        val preferences = userRepository.observePreferences().first()
        if (!preferences.remindersEnabled || !preferences.onboardingCompleted) {
            scheduler.cancel()
            return
        }

        val profile = userRepository.observeProfile().first()
        val trigger = calculateNextReminder(
            now = LocalDateTime.now(clock),
            routine = taskRepository.getActiveRoutine(),
            classDays = profile.classDays,
        )

        if (trigger == null) scheduler.cancel() else scheduler.schedule(trigger)
    }
}