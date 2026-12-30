package com.yortch.confirmationsaints.ui.screens.calendar

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.yortch.confirmationsaints.localization.AppStrings
import com.yortch.confirmationsaints.localization.LocalAppLanguage
import com.yortch.confirmationsaints.ui.components.SaintRow
import com.yortch.confirmationsaints.util.capitalized
import com.yortch.confirmationsaints.util.feastDateText
import com.yortch.confirmationsaints.util.feastDayKey
import com.yortch.confirmationsaints.util.feastMonthGrid
import com.yortch.confirmationsaints.util.saintsForFeastDate
import com.yortch.confirmationsaints.viewmodel.SaintListViewModel
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.time.temporal.WeekFields
import java.util.Locale

@Composable
fun FeastCalendarScreen(
    onSaintClick: (String) -> Unit,
    viewModel: SaintListViewModel = hiltViewModel(),
) {
    val language = LocalAppLanguage.current
    val locale = remember(language) { Locale.forLanguageTag(language.code) }
    val state by viewModel.state.collectAsStateWithLifecycle()
    var selectedDay by rememberSaveable { mutableLongStateOf(LocalDate.now().toEpochDay()) }
    var browsedMonth by rememberSaveable {
        mutableLongStateOf(LocalDate.ofEpochDay(selectedDay).withDayOfMonth(1).toEpochDay())
    }
    val selectedDate = LocalDate.ofEpochDay(selectedDay)
    val month = YearMonth.from(LocalDate.ofEpochDay(browsedMonth))
    val saints = remember(state.saints, selectedDate) { saintsForFeastDate(state.saints, selectedDate) }
    val feastDays = remember(state.saints) { state.saints.mapNotNull { it.feastDay }.toSet() }
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
    ) {
        item(key = "calendar") {
            FeastMonth(
                month = month,
                selectedDate = selectedDate,
                feastDays = feastDays,
                locale = locale,
                onMonth = { browsedMonth = it.atDay(1).toEpochDay() },
                onSelect = { selectedDay = it.toEpochDay() },
            )
        }
        item(key = "date") {
            Text(
                feastDateText(selectedDate, locale),
                modifier = Modifier.padding(top = 8.dp, bottom = 4.dp).semantics { heading() },
                style = MaterialTheme.typography.titleMedium,
            )
        }
        when {
            state.isLoading || state.language != language -> item {
                Text(AppStrings.localized("Content Loading...", language))
            }
            saints.isEmpty() -> item {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(AppStrings.localized("No Saints Found", language), style = MaterialTheme.typography.titleMedium)
                    Text(AppStrings.localized("No saints have a feast day on this date.", language))
                }
            }
            else -> items(saints, key = { "saint:${it.id}" }) { saint ->
                SaintRow(
                    saint = saint,
                    modifier = Modifier.fillMaxWidth().clickable { onSaintClick(saint.id) },
                )
                HorizontalDivider()
            }
        }
    }
}

@Composable
private fun FeastMonth(
    month: YearMonth,
    selectedDate: LocalDate,
    feastDays: Set<String>,
    locale: Locale,
    onMonth: (YearMonth) -> Unit,
    onSelect: (LocalDate) -> Unit,
) {
    val language = LocalAppLanguage.current
    val firstDay = remember(locale) { WeekFields.of(locale).firstDayOfWeek }
    val weeks = remember(month, firstDay) { feastMonthGrid(month, firstDay) }
    var showYearMenu by remember { mutableStateOf(false) }
    val monthLabel = remember(month, locale) {
        val pattern = if (locale.language == "es") "LLLL 'de' uuuu" else "LLLL uuuu"
        month.format(DateTimeFormatter.ofPattern(pattern, locale)).capitalized(locale)
    }
    Column {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.heightIn(min = 48.dp)
                        .clickable(role = Role.Button) { showYearMenu = true },
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(monthLabel, style = MaterialTheme.typography.titleMedium)
                    Icon(Icons.Filled.KeyboardArrowDown, contentDescription = null)
                }
                DropdownMenu(expanded = showYearMenu, onDismissRequest = { showYearMenu = false }) {
                    for ((label, yearDelta) in listOf("Previous Year" to -1L, "Next Year" to 1L)) {
                        DropdownMenuItem(
                            text = { Text(AppStrings.localized(label, language)) },
                            onClick = {
                                showYearMenu = false
                                onMonth(month.plusYears(yearDelta))
                            },
                        )
                    }
                }
            }
            IconButton(onClick = { onMonth(month.minusMonths(1)) }) {
                Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, AppStrings.localized("Previous Month", language))
            }
            IconButton(onClick = { onMonth(month.plusMonths(1)) }) {
                Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, AppStrings.localized("Next Month", language))
            }
        }
        Row {
            repeat(7) { index ->
                Box(Modifier.weight(1f), contentAlignment = Alignment.Center) {
                    Text(
                        firstDay.plus(index.toLong()).getDisplayName(TextStyle.NARROW_STANDALONE, locale)
                            .uppercase(locale),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
        weeks.forEach { week ->
            Row {
                week.forEach { date ->
                    if (date == null) {
                        Box(Modifier.weight(1f).heightIn(min = 48.dp))
                    } else {
                        val isSelected = date == selectedDate
                        val hasFeast = feastDayKey(date) in feastDays
                        val dateLabel = feastDateText(date, locale)
                        val label = if (hasFeast) {
                            "$dateLabel, ${AppStrings.localized("Feast Date", language)}"
                        } else {
                            dateLabel
                        }
                        Box(
                            modifier = Modifier.weight(1f).heightIn(min = 48.dp)
                                .clickable(role = Role.Button) { onSelect(date) }
                                .semantics {
                                    contentDescription = label
                                    selected = isSelected
                                },
                            contentAlignment = Alignment.Center,
                        ) {
                            Column(
                                modifier = Modifier.background(
                                    if (isSelected) MaterialTheme.colorScheme.primaryContainer else Color.Transparent,
                                    CircleShape,
                                ).padding(horizontal = 8.dp, vertical = 4.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(1.dp),
                            ) {
                                Text(
                                    date.dayOfMonth.toString(),
                                    modifier = Modifier.clearAndSetSemantics {},
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer
                                    else MaterialTheme.colorScheme.onSurface,
                                )
                                Box(Modifier.size(4.dp).background(
                                    if (hasFeast) MaterialTheme.colorScheme.error else Color.Transparent,
                                    CircleShape,
                                ))
                            }
                        }
                    }
                }
            }
        }
    }
}
