package com.yortch.confirmationsaints.util

import com.yortch.confirmationsaints.data.model.Saint
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.MonthDay
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.time.format.TextStyle
import java.util.Locale

private val feastDayFormat = DateTimeFormatter.ofPattern("MM-dd", Locale.ROOT)

internal fun saintsForFeastDate(saints: List<Saint>, date: LocalDate): List<Saint> {
    val feastDay = feastDayKey(date)
    return saints.filter { it.feastDay == feastDay }.sortedWith(SaintNameComparator)
}

internal fun feastDayKey(date: LocalDate): String = MonthDay.from(date).format(feastDayFormat)

internal fun String.capitalized(locale: Locale): String = replaceFirstChar { it.titlecase(locale) }

internal fun feastDateText(date: LocalDate, locale: Locale): String {
    if (locale.language == "es") {
        val weekday = date.dayOfWeek.getDisplayName(TextStyle.FULL, locale).capitalized(locale)
        val month = date.month.getDisplayName(TextStyle.FULL, locale).capitalized(locale)
        return "$weekday, ${date.dayOfMonth} de $month de ${date.year}"
    }
    return date.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.FULL).withLocale(locale))
}

internal fun feastMonthGrid(month: YearMonth, firstWeekday: DayOfWeek): List<List<LocalDate?>> {
    val offset = (month.atDay(1).dayOfWeek.value - firstWeekday.value + 7) % 7
    val dayCount = month.lengthOfMonth()
    val cellCount = ((offset + dayCount + 6) / 7) * 7
    return List(cellCount) { index ->
        val day = index - offset + 1
        if (day in 1..dayCount) month.atDay(day) else null
    }.chunked(7)
}
