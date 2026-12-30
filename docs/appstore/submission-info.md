# App Store Connect Submission — Confirmation Saints (iOS)

These notes are for the iOS/App Store release only. Android/Google Play notes are tracked separately in `docs/android/submission-info.md` because platform-specific fixes may differ.

## What's New in iOS Version 1.2.0

- New **Calendar** tab: browse month by month and see which saints celebrate their feast on any date.
- Days with a saint's feast are marked with a small dot; tap a date to see those saints directly below the compact calendar.
- Spanish dates now capitalize the weekday and month (for example, "Miércoles, 8 de Julio de 2026").
- 32 new bilingual saint profiles, bringing the library to 150 saints — including St. Nicholas, St. Francis Xavier, St. Bernadette, St. Vincent de Paul, St. Jerome, St. Francis de Sales, St. Damien of Molokai, St. Junípero Serra, St. John Vianney, St. Rita of Cascia, St. Martha, St. Valentine, St. Toribio Romo, St. Turibius of Mogrovejo, Bl. Zeferino Namuncurá, and Bl. Fulton Sheen.
- New **Oceania** region in Explore, and saints from North and South America now appear under **Americas**.

### App Store Connect Release Notes (English)

```
• New Calendar tab: find saints by feast day.
• 32 new saints — now 150 in all, including St. Nicholas, St. Bernadette, St. John Vianney, St. Rita and Bl. Fulton Sheen.
```

---

## What's New in iOS Version 1.1.1 (previous release — build 16)

- Added a **Rate & Review** action in Settings (between "App Info" and "Onboarding") that opens the App Store review page directly, so you can rate the app without leaving Settings.
- Corrected St. María Troncatti's profile: her portrait attribution now correctly credits the official FMA (Salesian Sisters) canonization logo and its authorized use, fixing a labeling issue from the prior release.
- General stability and content-quality improvements, including strengthened automated checks that keep English and Spanish saint data in sync.

### App Store Connect Release Notes (English)

```
• Added a Rate & Review option in Settings so you can quickly leave a review.
• Fixed an attribution/labeling issue on St. María Troncatti's profile image.
• General stability and content-quality improvements.
```

---

## History: iOS Version 1.1.0 (prepared, never submitted to the App Store)

Version 1.1.0 (build 14) was fully prepared in a prior cycle — adding 12 new bilingual saint and blessed profiles, each with a full English and Spanish biography and patronage, plus quality and platform improvements for the latest iOS releases. Ten of the twelve new profiles included a licensed portrait image; two recently canonized profiles intentionally shipped without one because no free/CC-licensed portrait could be verified.

This version was **never uploaded/submitted to App Store Connect** — no release tag or submission record exists for it, and it was superseded by 1.1.1 before submission. Preserved here for historical accuracy; do not present it as a released version.

At the time, St. María Troncatti's Spanish `image.attribution` was accidentally left as an exact, untranslated copy of the English text — this is the labeling issue fixed in 1.1.1 above.

---

## What's New in iOS Version 1.0.4 (previous release)

This release adds three new saint profiles for Confirmation candidates to explore: St. Margaret Mary Alacoque, St. Benedict of Nursia, and St. Peter of Saint Joseph de Betancur.

Saint information has also been refreshed to reflect the canonization status of St. Carlo Acutis and St. Pier Giorgio Frassati.

Onboarding copy has been cleaned up by removing an unimplemented Feast Day feature claim, keeping the welcome experience aligned with what the app currently offers.

---

## 1. Screenshots (iPhone 6.3" 1206 × 2622px required; 6.9" 1320 × 2868px in `6.9-inch/`)

You'll need to capture these from the simulator. Here are the recommended screens:

| # | Screen | What to show |
|---|--------|-------------|
| 1 | Welcome | The onboarding/splash screen |
| 2 | Saints List | Main saints tab with a few saints visible |
| 3 | Saint Detail | A popular saint (e.g., St. Francis of Assisi) showing bio, quote, feast day |
| 4 | Explore/Filters | Category browse with filter chips active |
| 5 | About | The "What is Confirmation?" section |
| 6 | Settings (Spanish) | Show bilingual capability — settings in Spanish |

**To capture from simulator:**
```bash
xcrun simctl io booted screenshot screenshot1.png
```
Or use Cmd+S in the Simulator app.

---

## 2. Promotional Text (170 chars max)

Find your Confirmation saint! Browse 150 saints, see who is celebrated each day on the new feast-day calendar, and filter by interest, age & region. Offline & private.

---

## 3. Description (4000 chars max)

Preparing for Catholic Confirmation? Confirmation Saints helps you find and choose the perfect patron saint for your Confirmation journey.

Browse 150 Catholic saints with rich biographies, inspirational quotes, feast days, and beautiful images — all sourced from trusted Catholic resources including Loyola Press, FOCUS, Lifeteen, Ascension Press, Hallow, and the Catholic Encyclopedia.

FIND YOUR SAINT
• Search by name, patron association, or country of origin
• Filter by interest — sports, music, science, education, medicine & more
• Discover young saints, married saints, religious, and martyrs
• Explore by region: Europe, Americas, Africa, Asia, Middle East, and Oceania
• Browse by historical era from the Early Church to contemporary saints

FEAST-DAY CALENDAR
• Browse the calendar month by month
• Tap any date to see which saints are celebrated

LEARN ABOUT CONFIRMATION
• Understand what the Sacrament of Confirmation is
• Learn the tradition of choosing a Confirmation name
• Get tips for finding the saint that resonates with you

RICH SAINT PROFILES
• Detailed biographies for every saint
• Inspirational quotes attributed to each saint
• Feast day information
• Patron saint associations and why they're great for Confirmation
• Source citations so you can explore further

BILINGUAL
• Full content in English and Spanish
• Switch languages instantly in settings
• All saint details, categories, and UI update in real time

PRIVATE & OFFLINE
• No account required
• No tracking, no analytics, no ads
• Everything works completely offline
• Your data stays on your device

Designed for teenagers preparing for Confirmation and adults receiving the sacrament later in life. Whether you're a candidate, sponsor, catechist, or parent — Confirmation Saints makes the journey of choosing a patron saint meaningful and personal.

Optimized for iPhone and iPad with native SwiftUI design, VoiceOver accessibility, Dynamic Type support, and Dark Mode.

---

## 4. Keywords (100 chars max, comma-separated)

```
confirmation,saint,catholic,patron,sacrament,feast,spirit,choose,finder,saints,church,sponsor,name
```
(98 characters)

---

## 5. Support URL

```
https://yortch.github.io/confirmation-saints/support.html
```

---

## 6. Marketing URL

```
https://yortch.github.io/confirmation-saints/
```

---

## 7. Copyright

```
© 2026 Jorge Balderas
```

---

## 8. Routing App Coverage File

**Not applicable.** This is only for routing/navigation apps (like maps or transit apps). Skip this field — leave it empty.

---

## Additional App Store Connect Fields

### App Category
- **Primary:** Reference
- **Secondary:** Education

### Age Rating
- **4+** (no objectionable content)

### Price
- **Free**

### Privacy Policy URL
```
https://yortch.github.io/confirmation-saints/privacy-policy.html
```

### App Privacy (Data Collection)
- **Data Not Collected** — The app does not collect any user data

### Version
```
1.2.0
```

### Build
```
17
```

### Bundle ID
```
com.jorgebalderas.ConfirmationSaints
```
