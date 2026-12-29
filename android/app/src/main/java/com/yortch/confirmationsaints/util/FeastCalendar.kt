package com.yortch.confirmationsaints.util

import com.yortch.confirmationsaints.data.model.Saint
import java.time.Instant
import java.time.LocalDate
import java.time.MonthDay
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import java.util.Locale

private val feastDayFormat = DateTimeFormatter.ofPattern("MM-dd", Locale.ROOT)

internal fun saintsForFeastDate(saints: List<Saint>, date: LocalDate): List<Saint> {
    val feastDay = MonthDay.from(date).format(feastDayFormat)
    return saints.filter { it.feastDay == feastDay }.sortedWith(SaintNameComparator)
}

// Material's picker stores dates at UTC midnight, regardless of the device's time zone.
internal fun LocalDate.toPickerMillis(): Long = atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli()

internal fun pickerDate(millis: Long): LocalDate =
    Instant.ofEpochMilli(millis).atOffset(ZoneOffset.UTC).toLocalDate()
