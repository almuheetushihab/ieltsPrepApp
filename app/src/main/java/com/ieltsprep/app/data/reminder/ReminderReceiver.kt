package com.ieltsprep.app.data.reminder

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.ieltsprep.app.domain.usecase.reminder.GetDueReminderTasksUseCase
import com.ieltsprep.app.domain.usecase.reminder.ScheduleNextReminderUseCase
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import javax.inject.Inject

/** Fires at a task time: shows the notification, then sets the next reminder. */
@AndroidEntryPoint
class ReminderReceiver : BroadcastReceiver() {

    @Inject lateinit var getDueReminderTasks: GetDueReminderTasksUseCase
    @Inject lateinit var notifier: ReminderNotifier
    @Inject lateinit var scheduleNextReminder: ScheduleNextReminderUseCase

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        if (intent.action != ReminderConstants.ACTION_REMINDER) return

        val taskIds = intent.getLongArrayExtra(ReminderConstants.EXTRA_TASK_IDS)?.toSet().orEmpty()
        val pendingResult = goAsync()
        CoroutineScope(SupervisorJob() + Dispatchers.Default).launch {
            try {
                // Even if showing fails, the chain must continue with the next reminder.
                runCatching { notifier.show(getDueReminderTasks(taskIds)) }
                runCatching { scheduleNextReminder() }
            } finally {
                pendingResult.finish()
            }
        }
    }
}