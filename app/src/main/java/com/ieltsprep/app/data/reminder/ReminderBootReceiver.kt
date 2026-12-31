package com.ieltsprep.app.data.reminder

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.ieltsprep.app.domain.usecase.reminder.ScheduleNextReminderUseCase
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Alarms are lost after a reboot, an app update or a time change.
 * This puts the next reminder back.
 */
@AndroidEntryPoint
class ReminderBootReceiver : BroadcastReceiver() {

    @Inject lateinit var scheduleNextReminder: ScheduleNextReminderUseCase

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        when (intent.action) {
            Intent.ACTION_BOOT_COMPLETED,
            Intent.ACTION_MY_PACKAGE_REPLACED,
            Intent.ACTION_TIMEZONE_CHANGED,
            Intent.ACTION_TIME_CHANGED,
                -> {
                val pendingResult = goAsync()
                CoroutineScope(SupervisorJob() + Dispatchers.Default).launch {
                    try {
                        runCatching { scheduleNextReminder() }
                    } finally {
                        pendingResult.finish()
                    }
                }
            }
        }
    }
}