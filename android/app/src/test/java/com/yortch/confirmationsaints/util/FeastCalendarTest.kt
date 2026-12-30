package com.yortch.confirmationsaints.util

import com.yortch.confirmationsaints.data.model.Saint
import com.yortch.confirmationsaints.localization.AppLanguage
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.YearMonth
import java.util.Locale

class FeastCalendarTest {
    @Test
    fun `all saints on the same month and day are returned in either year`() {
        val saints = listOf(
            saint("Zoe", "07-12"),
            saint("Unknown", "Unknown"),
            saint("Anna", "07-12"),
            saint("Missing", null),
            saint("Empty", ""),
            saint("Another day", "07-13"),
        )

        for (year in listOf(2026, 2030)) {
            assertEquals(
                listOf("Anna", "Zoe"),
                saintsForFeastDate(saints, LocalDate.of(year, 7, 12)).map { it.id },
            )
        }
        assertEquals(emptyList<Saint>(), saintsForFeastDate(saints, LocalDate.of(2026, 7, 14)))
    }

    @Test
    fun `leap day does not match neighboring days and formats without a year`() {
        val leapSaint = saint("Leap", "02-29")

        assertEquals(listOf(leapSaint), saintsForFeastDate(listOf(leapSaint), LocalDate.of(2028, 2, 29)))
        assertEquals(emptyList<Saint>(), saintsForFeastDate(listOf(leapSaint), LocalDate.of(2027, 2, 28)))
        assertEquals(emptyList<Saint>(), saintsForFeastDate(listOf(leapSaint), LocalDate.of(2027, 3, 1)))
        assertEquals("February 29", DateFormatting.formatFeastDay("02-29", AppLanguage.EN))
        assertEquals("29 de febrero", DateFormatting.formatFeastDay("02-29", AppLanguage.ES))
    }

    @Test
    fun `Spanish selected date capitalizes the weekday and month but not de`() {
        val date = LocalDate.of(2026, 7, 8)

        assertEquals("Miércoles, 8 de Julio de 2026", feastDateText(date, Locale.forLanguageTag("es")))
        assertEquals("Wednesday, July 8, 2026", feastDateText(date, Locale.US))
    }

    @Test
    fun `month grid uses only needed rows and respects the first weekday`() {
        val month = YearMonth.of(2026, 2)
        val sundayWeeks = feastMonthGrid(month, DayOfWeek.SUNDAY)
        val mondayWeeks = feastMonthGrid(month, DayOfWeek.MONDAY)

        assertEquals(4, sundayWeeks.size)
        assertEquals(5, mondayWeeks.size)
        assertEquals(month.atDay(1), sundayWeeks.first().first())
        assertEquals(month.atDay(1), mondayWeeks.first().last())
        assertEquals((1..28).map(month::atDay), mondayWeeks.flatten().filterNotNull())
    }

    private fun saint(name: String, feastDay: String?): Saint =
        Saint(id = name, name = name, feastDay = feastDay, biography = "")
}
