package com.ieltsprep.app.domain.util

import com.ieltsprep.app.domain.model.DayType
import java.time.DayOfWeek
import java.time.LocalDate

object DayTypeResolver {
    fun resolve(date: LocalDate, classDays: Set<DayOfWeek>): DayType =
        if (date.dayOfWeek in classDays) DayType.CLASS_DAY else DayType.FREE_DAY
}
