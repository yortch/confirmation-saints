import SwiftUI

struct SaintCalendarView: View {
    let viewModel: SaintListViewModel
    @Environment(\.appLanguage) private var language
    @Environment(\.timeZone) private var timeZone
    @State private var selectedDate = Date.now

    private var locale: Locale {
        Locale(identifier: language)
    }

    private var calendar: Calendar {
        var calendar = Calendar(identifier: .gregorian)
        calendar.locale = locale
        calendar.timeZone = timeZone
        return calendar
    }

    var body: some View {
        let saints = viewModel.saints(on: selectedDate, timeZone: timeZone)
        let formattedDate = selectedDate.formatted(
            Date.FormatStyle(date: .complete, time: .omitted, locale: locale, calendar: calendar, timeZone: timeZone)
        )

        NavigationStack {
            List {
                Section {
                    DatePicker(
                        AppStrings.localized("Feast Date", language: language),
                        selection: $selectedDate,
                        displayedComponents: .date
                    )
                    .datePickerStyle(.graphical)
                    .environment(\.locale, locale)
                    .environment(\.calendar, calendar)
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
