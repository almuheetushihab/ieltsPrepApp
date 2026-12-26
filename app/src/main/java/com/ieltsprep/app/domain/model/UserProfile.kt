package com.ieltsprep.app.domain.model

import java.time.DayOfWeek
import java.time.LocalDate

enum class ExamType { ACADEMIC, GENERAL }

data class UserProfile(
    val name: String,
    val targetBand: Double,
    val examDate: LocalDate?,
    val examType: ExamType,
    val classDays: Set<DayOfWeek>,
    val classStartMinutes: Int,
    val classEndMinutes: Int,
    val dailyMinutes: Int,
) {
    companion object {
        val Default = UserProfile(
            name = "",
            targetBand = 7.0,
            examDate = null,
            examType = ExamType.ACADEMIC,
            classDays = setOf(DayOfWeek.SUNDAY, DayOfWeek.TUESDAY, DayOfWeek.THURSDAY),
            classStartMinutes = 16 * 60 + 30,
            classEndMinutes = 20 * 60 + 30,
            dailyMinutes = 90,
        )
    }
}
