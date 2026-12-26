package com.ieltsprep.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/** Single row table. The profile always has id 1. */
@Entity(tableName = "user_profile")
data class UserProfileEntity(
    @PrimaryKey val id: Int = 1,
    val name: String,
    val targetBand: Double,
    val examDateEpochDay: Long?,
    val examType: String,
    /** DayOfWeek values, 1 = Monday ... 7 = Sunday. */
    val classDays: List<Int>,
    val classStartMinutes: Int,
    val classEndMinutes: Int,
    val dailyMinutes: Int,
)
