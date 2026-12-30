import SwiftUI
import UIKit
import XCTest
@testable import CatholicSaints

final class SaintCalendarTests: XCTestCase {
    @MainActor
    func testReturnsAllBundledSaintsForMonthAndDayRegardlessOfYearOrSearch() throws {
        let viewModel = SaintListViewModel()
        viewModel.searchText = "Not a saint name"
        let dates = try ["2026-07-12T12:00:00Z", "2030-07-12T12:00:00Z"].map(date)

        for language in ["en", "es"] {
            viewModel.loadData(language: language)
            for day in dates {
                XCTAssertEqual(Set(viewModel.saints(on: day, timeZone: .gmt).map(\.id)), [
                    "louis-martin", "zelie-martin"
                ])
            }
        }
    }

    @MainActor
    func testMatchesLeapDayInLocalTimeAndExcludesUnknownDates() throws {
        let viewModel = SaintListViewModel()
        viewModel.saints = try [
            saint(id: "leap-day", feastDay: "02-29"),
            saint(id: "unknown", feastDay: "unknown"),
            saint(id: "empty", feastDay: ""),
            saint(id: "missing", feastDay: nil)
        ]
        let day = try date("2028-03-01T02:00:00Z")
        let west = try XCTUnwrap(TimeZone(secondsFromGMT: -8 * 60 * 60))

        XCTAssertEqual(viewModel.saints(on: day, timeZone: west).map(\.id), ["leap-day"])
        XCTAssertTrue(viewModel.saints(on: day, timeZone: .gmt).isEmpty)
    }

    func testSpanishFeastDateCapitalizesOnlyWeekdayAndMonth() throws {
        var calendar = Calendar(identifier: .gregorian)
        calendar.locale = Locale(identifier: "es")
        calendar.timeZone = .gmt

        XCTAssertEqual(
            SaintDateFormatter.feastDate(try date("2026-07-08T12:00:00Z"), calendar: calendar),
            "Miércoles, 8 de Julio de 2026"
        )
    }

    @MainActor
    func testCompactCalendarFitsSixWeeksIn330Points() throws {
        var gregorian = Calendar(identifier: .gregorian)
        gregorian.firstWeekday = 1
        gregorian.timeZone = .gmt
        let calendar = FeastDayCalendar(
            selection: .constant(try date("2026-08-01T12:00:00Z")),
            calendar: gregorian,
            feastDays: ["07-12"]
        )
        let host = UIHostingController(rootView: calendar)
        let size = host.sizeThatFits(in: CGSize(width: 350, height: 600))

        XCTAssertGreaterThanOrEqual(size.height, 6 * 44)
        XCTAssertLessThanOrEqual(size.height, 330)
    }

    private func date(_ isoDate: String) throws -> Date {
        try XCTUnwrap(ISO8601DateFormatter().date(from: isoDate))
    }

    private func saint(id: String, feastDay: String?) throws -> Saint {
        var fields: [String: Any] = [
            "id": id, "name": id, "biography": "",
            "patronOf": [], "tags": [], "affinities": [], "sources": []
        ]
        fields["feastDay"] = feastDay
        return try JSONDecoder().decode(Saint.self, from: JSONSerialization.data(withJSONObject: fields))
    }
}
