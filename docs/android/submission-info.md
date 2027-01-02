# Google Play Console Submission — Confirmation Saints (Android)

These notes are Android-specific. Keep App Store/iOS submission copy in `docs/appstore/submission-info.md` so platform-only fixes do not accidentally appear in the wrong store listing. Spanish release notes live in `docs/android/submission-info-es.md`.

## Android v1.2.0 Update Notes (ready to upload — awaiting upload key reset confirmation)

Version metadata: `versionName` 1.2.0 / `versionCode` 7. Targets Android 16 (API 36), satisfying Google Play's target API level requirement.

## What's New in v1.2.0

- New **Calendar** tab: browse month by month and see which saints celebrate their feast on any date.
- Days with a saint's feast are marked with a small dot; tap a date to see those saints directly below the compact calendar.
- Spanish dates now capitalize the weekday and month (for example, "Miércoles, 8 de Julio de 2026").
- 32 new bilingual saint profiles, bringing the library to 150 saints — including St. Nicholas, St. Francis Xavier, St. Bernadette, St. Vincent de Paul, St. Jerome, St. Francis de Sales, St. Damien of Molokai, St. Junípero Serra, St. John Vianney, St. Rita of Cascia, St. Martha, St. Valentine, St. Toribio Romo, St. Turibius of Mogrovejo, Bl. Zeferino Namuncurá, and Bl. Fulton Sheen.
- New **Oceania** region in Explore, and saints from North and South America now appear under **Americas**.

### Google Play Release Notes (English)

```
• New Calendar tab: find saints by feast day.
• 32 new saints — now 150 in all, including St. Nicholas, St. Bernadette, St. John Vianney, St. Rita and Bl. Fulton Sheen.
```

## Release Steps for v1.2.0

1. **Confirm the upload key reset is complete.** Play Console → Confirmation Saints → Test and release → App integrity → App signing. The upload key certificate should match `~/Documents/confirmation-saints-keys/upload_certificate.pem` and no reset request should be pending. Bundles signed with the new key are rejected until the reset takes effect.
2. **Check local signing config.** `android/keystore.properties` (gitignored) must point to `upload-keystore.jks` with alias `upload`; PKCS12 uses the same password for `storePassword` and `keyPassword`.
3. **Build the signed bundle from the release tag:**
   ```bash
   git checkout v1.2.0
   cd android
   JAVA_HOME=$(/usr/libexec/java_home -v 17) ./gradlew --no-configuration-cache clean :app:bundleRelease
   keytool -printcert -jarfile app/build/outputs/bundle/release/app-release.aab | grep -E 'SHA1|Owner'
   git checkout develop
   ```
   Output: `android/app/build/outputs/bundle/release/app-release.aab`. The SHA-1 must match the new upload certificate.
4. **Create the release.** Test and release → Production (or Internal testing first) → Create new release → upload the `.aab` → confirm Play shows **1.2.0 (7)** → release name `1.2.0 (7)` → paste the release notes below (English and Spanish) → Next → Save → Send for review. Optionally use a staged rollout.
5. **Update the store listing** (Grow users → Store presence → Main store listing) with the short/full descriptions in "Store Listing Highlights", and replace the phone screenshots with `docs/android/phone-screenshot-1..7-*.png` (English) and `docs/android/es/phone-screenshot-1..7-*.png` (Spanish). All are 1080×2160 without alpha and show the Calendar tab.
6. **After approval:** update the metadata table below to show 1.2.0 / 7 live in production.

---

## What's New in v1.1.1 (previous release — live, versionCode 6)

- Added a **Rate & Review** action in Settings (between "App Info" and "Onboarding"), using the Google Play In-App Review API with a Play Store fallback link, so users can rate the app without leaving it.
- Corrected St. María Troncatti's profile: her portrait attribution now correctly credits the official FMA (Salesian Sisters) canonization logo and its authorized use, fixing a labeling issue from the prior release.
- General stability, translation-accuracy, and content-quality improvements, including strengthened automated checks that keep English and Spanish saint data in sync.

### Google Play Release Notes (English)

```
• Added a Rate & Review option in Settings so you can quickly leave a review.
• Fixed an attribution/labeling issue on St. María Troncatti's profile image.
• General stability and content-quality improvements.
```

### Version code note

The production release on Google Play is currently `versionName` 1.0.2 / `versionCode` 3 (see table below). Git history shows a prior attempt (`versionCode` 4 / `versionName` 1.0.3, commit `dbde3a7`) was bumped "to fix a Play Console upgrade-path error" and then reverted in commit `5bd946b` because "the released production version on Google Play is 1.0.2 (versionCode 3)". Since Google Play permanently retires any `versionCode` once uploaded to *any* track — even a discarded/rejected draft — `versionCode` 4 cannot be safely assumed to be free. `versionCode` 5 / `versionName` 1.1.0 was prepared locally in a prior cycle (12 new bilingual saint profiles, Android 16/API 36 target) but was **never uploaded to Google Play** — that release was superseded before submission. This release uses `versionCode` 6 / `versionName` 1.1.1, which folds in the 1.1.0 content plus the Rate & Review action and the Troncatti attribution fix, to avoid any possible collision with a discarded draft. **Before uploading, confirm in Play Console → App bundle explorer whether 4 or 5 were ever consumed**; if they were never uploaded, a lower `versionCode` may be reusable and this file adjusted accordingly.

### History: v1.1.0 (prepared locally, never uploaded)

`versionCode` 5 / `versionName` 1.1.0 was fully prepared in a prior cycle but was **not uploaded to Google Play** before this 1.1.1 cycle superseded it. Preserved here for record-keeping:

> Confirmation Saints now includes 12 new bilingual saint/blessed profiles — including St. Stanley Rother, St. Philip Neri, St. John of Nepomuk, St. Norbert of Xanten, St. Paschal Baylon, St. Ignatius Maloyan, St. José Gregorio Hernández, St. Vincenza Maria Poloni, Bl. María del Carmen Rendiles, Bl. Bartolo Longo, St. María Troncatti, and Bl. Peter To Rot — bringing the library to 118 saints, all available offline in English and Spanish. Eleven new licensed portrait/logo images were added. St. María Troncatti's profile uses the official FMA (Salesian Sisters) canonization logo, used unaltered under FMA's usage authorization. One profile (Bl. Peter To Rot, recently canonized) intentionally ships without an image because no free/CC-licensed portrait could be verified — see `tests/shared-content-parity.py`. This release also migrated the app to target Android 16 (API level 36) for continued Google Play compliance, with no user-facing behavior change.
>
> At the time, St. María Troncatti's Spanish `image.attribution` was accidentally left as an exact, untranslated copy of the English text — this is the labeling issue fixed in 1.1.1 above.

---

## Store Listing Highlights

### Short Description

```
Find your Confirmation saint: 150 saints, feast-day calendar, English & Spanish.
```
(80 characters — Play's limit)

### Full Description

Preparing for Catholic Confirmation? Confirmation Saints helps you find and choose the perfect patron saint for your Confirmation journey.

Browse 150 Catholic saints with biographies, inspirational quotes, feast days, patron associations, and beautiful images. Search by name or interest, explore categories by region (including Oceania), era and more, and use the new feast-day calendar to see which saints are celebrated on any date. Learn why choosing a Confirmation name is a meaningful Catholic tradition.

Built natively for Android with Material Design, TalkBack accessibility, and dark theme. Supports English and Spanish and works completely offline. No accounts, ads, analytics, or tracking.

---

## Android Release Metadata

| Field | Value |
|---|---|
| Version name (pending) | `1.2.0` |
| Version code (pending) | `7` |
| Version name (current production) | `1.1.1` |
| Version code (current production) | `6` |
| Package | `com.yortch.confirmationsaints` |
| Min SDK | API 26 |
| Target SDK | API 36 (Android 16) |
| Privacy | No data collected |
| Release status | Production — 1.1.1 live on Google Play; 1.2.0 tagged (`v1.2.0`) and ready to upload once the upload key reset is confirmed |
