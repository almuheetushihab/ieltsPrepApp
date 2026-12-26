package com.ieltsprep.app.core.util

import java.time.LocalTime
import java.time.format.DateTimeFormatter

private val TimeLabelFormatter = DateTimeFormatter.ofPattern("HH:mm")

/** Converts minutes since midnight (for example 480) to a label such as "08:00". */
fun Int.toTimeLabel(): String =
    LocalTime.of((this / 60).coerceIn(0, 23), (this % 60).coerceIn(0, 59)).format(TimeLabelFormatter)
