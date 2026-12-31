package com.ieltsprep.app.domain.model

import java.time.LocalDateTime

data class ReminderTrigger(
    val at: LocalDateTime,
    val taskIds: List<Long>,
)