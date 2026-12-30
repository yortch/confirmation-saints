---
name: "appstore-screenshots"
description: "Capture localized iOS App Store screenshots from real Simulator UI"
domain: "ios-release"
confidence: "medium"
source: "earned"
---

## Context
Use this when preparing App Store screenshots for Confirmation Saints. Screenshots should come from the real SwiftUI app running in Simulator, not renamed or mocked files.

## Pattern
1. Build the iOS simulator app with the existing Xcode project:
   ```bash
   cd ios && xcodebuild -project CatholicSaints.xcodeproj -scheme CatholicSaints -destination 'platform=iOS Simulator,id=<UDID>' CODE_SIGNING_ALLOWED=NO build -quiet
   ```
2. Install the built `.app` onto the target simulator.
3. Set app state before launch:
   ```bash
   xcrun simctl spawn <UDID> defaults write com.jorgebalderas.ConfirmationSaints appLanguage es
   xcrun simctl spawn <UDID> defaults write com.jorgebalderas.ConfirmationSaints hasSeenWelcome -bool true
   ```
4. Launch the app, wait for the splash overlay to clear, navigate using the Simulator UI, then capture with an absolute path:
   ```bash
   xcrun simctl io <UDID> screenshot /absolute/path/to/output.png
   ```
5. Verify dimensions with Pillow or `file`, and OCR/inspect enough text to confirm the language is correct.

## Device Targets and Output Layout
App Store Connect requires the **iPhone 6.3"** slot; the 6.9" slot is optional. Store files as:

| Slot | Size | English | Spanish |
|------|------|---------|---------|
| iPhone 6.3" (required, default) | 1206×2622 | `docs/appstore/NN-name.png` | `docs/appstore/es/NN-name.png` |
| iPhone 6.9" (optional) | 1320×2868 | `docs/appstore/6.9-inch/NN-name.png` | `docs/appstore/es/6.9-inch/NN-name.png` |
| iPad 13" | 2064×2752 | `docs/appstore/NN-ipad-name.png` | `docs/appstore/es/NN-ipad-name.png` |

- Capture iPhone shots on the iPhone 18 Pro Max simulator (1320×2868) into `6.9-inch/`, then produce the default 6.3" copies (same aspect ratio) with `sips -z 2622 1206 <6.9-inch file> --out <parent folder file>`. Alternatively capture natively on an iPhone 17 / iPhone 18 Pro simulator (1206×2622).
- iPad: iPad Pro 13-inch (M5) simulator.
- Use the same file name in every slot folder so the sets stay aligned.
- Clean the status bar first: `xcrun simctl status_bar <UDID> override --time 9:41 --batteryState charged --batteryLevel 100 --cellularBars 4 --wifiBars 3`.
- iPhone Duo is a foldable (1398×2034 folded / 2007×2853 unfolded) and does not fit either iPhone slot.

## Gotchas
- Use the app's in-app `appLanguage` setting; simulator locale alone does not update `@AppStorage("appLanguage")`.
- In this environment, `simctl io screenshot` failed for relative output paths but succeeded with absolute paths.
- Wait several seconds after launch so the splash screen does not cover the target UI.
