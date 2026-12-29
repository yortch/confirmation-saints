package com.yortch.confirmationsaints.ui.screens.calendar

import android.content.res.Configuration
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.yortch.confirmationsaints.localization.AppStrings
import com.yortch.confirmationsaints.localization.LocalAppLanguage
import com.yortch.confirmationsaints.ui.components.SaintRow
import com.yortch.confirmationsaints.ui.screens.saints.EmptyMessage
import com.yortch.confirmationsaints.util.pickerDate
import com.yortch.confirmationsaints.util.saintsForFeastDate
import com.yortch.confirmationsaints.util.toPickerMillis
import com.yortch.confirmationsaints.viewmodel.SaintListViewModel
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.util.Locale

@Composable
fun FeastCalendarScreen(
    onSaintClick: (String) -> Unit,
    viewModel: SaintListViewModel = hiltViewModel(),
) {
    val language = LocalAppLanguage.current
    val locale = remember(language) { Locale.forLanguageTag(language.code) }
    val dateFormatter = remember(locale) {
        DateTimeFormatter.ofLocalizedDate(FormatStyle.FULL).withLocale(locale)
    }
    val state by viewModel.state.collectAsStateWithLifecycle()
    var selectedDay by rememberSaveable { mutableLongStateOf(LocalDate.now().toEpochDay()) }
    var showPicker by rememberSaveable { mutableStateOf(false) }
    val selectedDate = LocalDate.ofEpochDay(selectedDay)
    val saints = remember(state.saints, selectedDay) {
        saintsForFeastDate(state.saints, selectedDate)
    }

    Column(Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text(selectedDate.format(dateFormatter), style = MaterialTheme.typography.titleLarge)
            OutlinedButton(onClick = { showPicker = true }) {
                Text(AppStrings.localized("Choose a date", language))
            }
        }

        when {
            state.isLoading || state.language != language -> EmptyMessage(
                title = AppStrings.localized("Content Loading...", language),
            )
            saints.isEmpty() -> EmptyMessage(
                title = AppStrings.localized("No Saints Found", language),
                subtitle = AppStrings.localized("No saints have a feast day on this date.", language),
            )
            else -> key(selectedDay) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                ) {
                    items(saints, key = { it.id }) { saint ->
                        SaintRow(
                            saint = saint,
                            modifier = Modifier.fillMaxWidth().clickable { onSaintClick(saint.id) },
                        )
                        HorizontalDivider()
                    }
                }
            }
        }
    }

    if (showPicker) {
        FeastDatePicker(
            selectedDate = selectedDate,
            locale = locale,
            onDismiss = { showPicker = false },
            onSelect = { date ->
                selectedDay = date.toEpochDay()
                showPicker = false
            },
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun FeastDatePicker(
    selectedDate: LocalDate,
    locale: Locale,
    onDismiss: () -> Unit,
    onSelect: (LocalDate) -> Unit,
) {
    val context = LocalContext.current
    val configuration = LocalConfiguration.current
    // The app language is independent of the device locale. Scope both the
    // picker's date formatting and its built-in strings to the app language.
    val localizedContext = remember(context, configuration, locale) {
        val localizedConfiguration = Configuration(configuration).apply { setLocale(locale) }
        context.createConfigurationContext(localizedConfiguration)
    }
    val language = LocalAppLanguage.current
    CompositionLocalProvider(
        LocalConfiguration provides localizedContext.resources.configuration,
        LocalContext provides localizedContext,
    ) {
        val state = rememberDatePickerState(initialSelectedDateMillis = selectedDate.toPickerMillis())
        DatePickerDialog(
            onDismissRequest = onDismiss,
            confirmButton = {
                TextButton(
                    enabled = state.selectedDateMillis != null,
                    onClick = { state.selectedDateMillis?.let { onSelect(pickerDate(it)) } },
                ) {
                    Text(AppStrings.localized("OK", language))
                }
            },
            dismissButton = {
                TextButton(onClick = onDismiss) {
                    Text(AppStrings.localized("Cancel", language))
                }
            },
        ) {
            DatePicker(
                state = state,
                modifier = Modifier.verticalScroll(rememberScrollState()),
                showModeToggle = false,
            )
        }
    }
}
