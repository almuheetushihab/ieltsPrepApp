package com.ieltsprep.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "routine_task")
data class RoutineTaskEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    /** TaskType name. */
    val type: String,
    val durationMin: Int,
    val timeOfDayMinutes: Int,
    /** DayType name. */
    val dayType: String,
    val sortOrder: Int = 0,
    val isActive: Boolean = true,
)
