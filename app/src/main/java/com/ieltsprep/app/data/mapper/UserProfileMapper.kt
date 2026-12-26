package com.ieltsprep.app.data.mapper

import com.ieltsprep.app.data.local.entity.UserProfileEntity
import com.ieltsprep.app.domain.model.ExamType
import com.ieltsprep.app.domain.model.UserProfile
import java.time.DayOfWeek
import java.time.LocalDate

fun UserProfileEntity.toDomain() = UserProfile(
    name = name,
    targetBand = targetBand,
    examDate = examDateEpochDay?.let(LocalDate::ofEpochDay),
    examType = ExamType.valueOf(examType),
    classDays = classDays.map(DayOfWeek::of).toSet(),
    classStartMinutes = classStartMinutes,
    classEndMinutes = classEndMinutes,
    dailyMinutes = dailyMinutes,
)

fun UserProfile.toEntity() = UserProfileEntity(
    name = name,
    targetBand = targetBand,
    examDateEpochDay = examDate?.toEpochDay(),
    examType = examType.name,
    classDays = classDays.map { it.value }.sorted(),
    classStartMinutes = classStartMinutes,
    classEndMinutes = classEndMinutes,
    dailyMinutes = dailyMinutes,
)
