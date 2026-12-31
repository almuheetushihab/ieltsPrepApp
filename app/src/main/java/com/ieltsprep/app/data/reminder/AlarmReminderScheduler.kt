package com.ieltsprep.app.data.reminder

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import com.ieltsprep.app.domain.model.ReminderTrigger
import com.ieltsprep.app.domain.scheduler.ReminderScheduler
import dagger.hilt.android.qualifiers.ApplicationContext
import java.time.Clock
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.jvm.java

/**
 * Keeps exactly one alarm pending: the next reminder.
 * Uses an exact alarm when the user allows it, otherwise a close-to-exact one.
 */
@Singleton
class AlarmReminderScheduler @Inject constructor(
    @ApplicationContext private val context: Context,
    private val clock: Clock,
) : ReminderScheduler {

    private val alarmManager: AlarmManager = context.getSystemService(AlarmManager::class.java)

    override fun schedule(trigger: ReminderTrigger) {
        val triggerAtMillis = trigger.at.atZone(clock.zone).toInstant().toEpochMilli()
        val pendingIntent = buildPendingIntent(trigger.taskIds)

        val canUseExact = Build.VERSION.SDK_INT < Build.VERSION_CODES.S || alarmManager.canScheduleExactAlarms()
        try {
            if (canUseExact) {
                alarmManager.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, triggerAtMillis, pendingIntent)
            } else {
                alarmManager.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, triggerAtMillis, pendingIntent)
            }
        } catch (e: SecurityException) {
            // The exact alarm permission was taken away in the meantime.
            alarmManager.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, triggerAtMillis, pendingIntent)
        }
    }

    override fun cancel() {
        alarmManager.cancel(buildPendingIntent(emptyList()))
    }

    // Extras do not matter when the system compares pending intents, so cancel() finds the same one.
    private fun buildPendingIntent(taskIds: List<Long>): PendingIntent {
        val intent = Intent(context, ReminderReceiver::class.java)
            .setAction(ReminderConstants.ACTION_REMINDER)
            .putExtra(ReminderConstants.EXTRA_TASK_IDS, taskIds.toLongArray())
        return PendingIntent.getBroadcast(
            context,
            ReminderConstants.ALARM_REQUEST_CODE,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
    }
}