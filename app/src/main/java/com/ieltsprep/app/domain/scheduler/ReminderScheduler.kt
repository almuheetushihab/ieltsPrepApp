package com.ieltsprep.app.domain.scheduler

import com.ieltsprep.app.domain.model.ReminderTrigger

interface ReminderScheduler {
    fun schedule(trigger: ReminderTrigger)
    fun cancel()
}