import SwiftUI

struct SaintCalendarView: View {
    let viewModel: SaintListViewModel
    @Environment(\.appLanguage) private var language
    @Environment(\.timeZone) private var timeZone
    @State private var selectedDate = Date.now

    private var calendar: Calendar {
        var calendar = Calendar(identifier: .gregorian)
        calendar.locale = Locale(identifier: language)
        calendar.timeZone = timeZone
        return calendar
    }

    var body: some View {
        let saints = viewModel.saints(on: selectedDate, timeZone: timeZone)
        let feastDays = Set(viewModel.saints.compactMap { $0.feastDay })
        let formattedDate = SaintDateFormatter.feastDate(selectedDate, calendar: calendar)

        NavigationStack {
            List {
                Section {
                    FeastDayCalendar(selection: $selectedDate, calendar: calendar, feastDays: feastDays)
                        .listRowInsets(EdgeInsets(top: 2, leading: 12, bottom: 2, trailing: 12))
                }

                Section {
                    if saints.isEmpty {
                        ContentUnavailableView(
                            AppStrings.localized("No Saints Found", language: language),
                            systemImage: "calendar",
                            description: Text(AppStrings.localized("No saints have a feast day on this date.", language: language))
                        )
                    } else {
                        ForEach(saints) { saint in
                            NavigationLink(value: saint.id) {
                                SaintRowView(saint: saint)
                            }
                        }
                    }
                } header: {
                    Text(formattedDate)
                        .textCase(nil)
                }
            }
            .listStyle(.plain)
            .navigationTitle(AppStrings.localized("Calendar", language: language))
            .navigationDestination(for: String.self) { saintId in
                SaintDetailView(saintId: saintId, viewModel: viewModel)
            }
        }
    }
}

struct FeastDayCalendar: View {
    @Binding var selection: Date
    let calendar: Calendar
    let feastDays: Set<String>
    @Environment(\.appLanguage) private var language
    @State private var browsedMonth: Date?
    @ScaledMetric(relativeTo: .body) private var scaledDayHeight = 44.0

    private var dayHeight: CGFloat { max(44, scaledDayHeight) }

    var body: some View {
        if let month = calendar.dateInterval(of: .month, for: browsedMonth ?? selection) {
            let days = calendar.range(of: .day, in: .month, for: month.start) ?? 1..<1
            let offset = (calendar.component(.weekday, from: month.start) - calendar.firstWeekday + 7) % 7
            let locale = calendar.locale ?? .current
            monthGrid(month: month.start, days: days, offset: offset, locale: locale)
        }
    }

    private func monthGrid(month: Date, days: Range<Int>, offset: Int, locale: Locale) -> some View {
        VStack(spacing: 0) {
            HStack(spacing: 0) {
                Menu {
                    Button(AppStrings.localized("Previous Year", language: language)) {
                        browsedMonth = calendar.date(byAdding: .year, value: -1, to: month)
                    }
                    Button(AppStrings.localized("Next Year", language: language)) {
                        browsedMonth = calendar.date(byAdding: .year, value: 1, to: month)
                    }
                } label: {
                    Label {
                        Text(monthTitle(for: month, locale: locale))
                    } icon: {
                        Image(systemName: "chevron.down")
                            .font(.caption2)
                    }
                    .font(.headline)
                    .frame(minHeight: 44)
                    .contentShape(Rectangle())
                }
                .buttonStyle(.borderless)
                Spacer(minLength: 4)
                monthButton(-1, month: month, next: false)
                monthButton(1, month: month, next: true)
            }
            HStack(spacing: 0) {
                ForEach(0..<7) { index in
                    Text(calendar.veryShortStandaloneWeekdaySymbols[(calendar.firstWeekday - 1 + index) % 7].uppercased(with: locale))
                        .font(.caption2)
                        .foregroundStyle(.secondary)
                        .frame(maxWidth: .infinity)
                }
            }
            .accessibilityHidden(true)

            LazyVGrid(columns: Array(repeating: GridItem(.flexible(), spacing: 0), count: 7), spacing: 0) {
                ForEach(0..<(offset + days.count), id: \.self) { index in
                    if index >= offset, let date = calendar.date(byAdding: .day, value: index - offset, to: month) {
                        dayButton(date)
                    } else {
                        Color.clear.frame(height: dayHeight)
                    }
                }
            }
        }
    }

    private func monthTitle(for month: Date, locale: Locale) -> String {
        let title = month.formatted(Date.FormatStyle(locale: locale, calendar: calendar, timeZone: calendar.timeZone)
            .month(.wide).year())
        return title.prefix(1).uppercased(with: locale) + title.dropFirst()
    }

    private func monthButton(_ step: Int, month: Date, next: Bool) -> some View {
        Button {
            browsedMonth = calendar.date(byAdding: .month, value: step, to: month)
        } label: {
            Image(systemName: next ? "chevron.forward" : "chevron.backward")
                .frame(width: 44, height: 44)
                .contentShape(Rectangle())
        }
        .buttonStyle(.borderless)
        .accessibilityLabel(AppStrings.localized(next ? "Next Month" : "Previous Month", language: language))
    }

    private func dayButton(_ date: Date) -> some View {
        let day = calendar.component(.day, from: date)
        let isSelected = calendar.isDate(date, inSameDayAs: selection)
        let hasFeast = feastDays.contains(SaintDateFormatter.feastDayKey(date, calendar: calendar))

        return Button {
            selection = date
        } label: {
            VStack(spacing: 1) {
                Text(day, format: .number)
                    .font(.subheadline)
                Circle().fill(hasFeast ? Color.accentColor : .clear).frame(width: 4, height: 4)
            }
            .padding(4)
            .frame(minWidth: 30)
            .background(isSelected ? Color.accentColor.opacity(0.18) : .clear, in: Circle())
            .frame(maxWidth: .infinity, minHeight: dayHeight)
            .contentShape(Rectangle())
        }
        .buttonStyle(.borderless)
        .foregroundStyle(isSelected ? Color.accentColor : Color.primary)
        .accessibilityLabel(SaintDateFormatter.feastDate(date, calendar: calendar))
        .accessibilityValue(hasFeast ? AppStrings.localized("Feast Date", language: language) : "")
        .accessibilityAddTraits(isSelected ? .isSelected : [])
    }
}
