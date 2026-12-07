# Changelog

Versions are tagged `vX.Y` on `main`. Dates are DD.MM.YYYY.

## 1.0 (07.12.2026)
- Version 1.0 (version code 30; 0.29 was only a test build on the phone, not released).
- Tiles: ⓘ stays on the line of the label's last word ("Days below / avg ⓘ"), never alone on the
  second line.
- Tiles: values and dates really line up now. 0.28 did not fix what was seen on the phone: the
  tiles with ⓘ ("Day change", "Average is", "vs average") had their numbers about 11 dp lower,
  because ⓘ was a separate text in a taller fallback font. ⓘ is now part of the label (it wraps with
  it on a narrow tile), and every label in a row is as tall as the row's tallest label, whatever
  makes it taller (two lines, ⓘ, a larger font size).

## 0.28 (07.12.2026)
- Tiles: values and dates line up on every row. When one label in a row takes two lines (e.g.
  "Day change ⓘ" on a narrow tile), the other labels in that row keep two lines too, so "Prev. close"
  and "Day change" show their numbers at the same height. Rows where every label fits on one line
  stay as compact as before.

## 0.27 (19.11.2026)
- Notifications stand out: MarketWatcher's own amber chart icon (was the generic "i") with amber
  colour, and every title starts with 🟠 (tests: "Test: 🟠 …").
- Reminder vibrations: a notification still unread (not opened or swiped away) is posted again
  every 120 minutes, so the phone vibrates again; at most 3 times, only 08:00–18:00 (a reminder due
  later is skipped). Settings switch (on), with a Test that reminds after about 1 minute.
- Removed the "Show notifications as messages" switch: Samsung's Smart alert (vibrate when the phone
  is picked up) ignored MarketWatcher's notifications as messages and as conversations (Galaxy S23+,
  19.11.2026); it reacts to Samsung Messages only.

## 0.26 (19.11.2026)
- Notifications are plain again by default: "Show notifications as messages" is off. Samsung's
  Smart alert (vibrate when the phone is picked up) did not react to MarketWatcher's message-style
  notifications on a Galaxy S23+; the switch stays for phones that may.
- Tile labels can take two lines, so longer ones ("Days below avg", "Yield curve 10y–2y") show in
  full. The Day change tile says "Prev. very sharp fall".
- History: the median sharp-fall and extreme-fall days a year tiles and the selected year's longest
  run below the average are removed. "Plain gap" and "Burst gap" open their explanation when tapped
  (the card is gone); both use every −3.00%-or-worse day since 2007, extreme falls included (83).
- History: new wide tile "Sharp fall days per year"; tapping it opens "Sharp fall days per year
  history", each year's days of −2% or worse (219 since 2007).

## 0.25 (19.11.2026)
- Every notification vibrates (fixed pattern), whatever the phone's default is. Android lets an app
  set a notification type's vibration only when it creates it, so all types are created again with
  new internal ids; a type turned off in Android settings stays off.
- Notifications are posted as messages ("MarketWatcher" as the sender, category message), so phone
  features that alert again for unread messages may include them. Samsung's Smart alert (vibrate
  when the phone is picked up) did not react to an adb test notification in message style (shell
  app, 19.11.2026); whether it reacts to MarketWatcher's own is to be seen on the phone. New
  Settings switch "Show notifications as messages" (on); off gives the plain notifications of 0.24.
- New Trend tile "Days below avg": closes in a row below the 200-day average (any amount below
  counts, so a day can count while "vs average" shows 0.0%), with the run's first day. Amber from
  10 days. On its own line below the Trend row.
- New notification "S&P 500 below its 200-day average for 10 days", once per run, own switch in
  Settings (on by default). 19 runs reached 10 days in 2007–2026, about one a year. Never on the
  first check after installing.
- Trend row order: 200-day avg · Average is · vs average.
- Day change tile: the previous very sharp fall (−3.00% or worse) before the day shown, and the
  years, months and days since it. Also in its ⓘ pop-up.
- Today: the day change tiles (Close, Prev. close, Day change) also under the past-year chart, for
  the selected day.
- History, below Recovery time: medians over the full years 2007–2025 (sharp-fall days a year 6,
  extreme-fall days a year 0, plain gap between very sharp falls 7 days, burst gap 4 months 2 days),
  the selected year's sharp-fall days and its longest run below the 200-day average, and a card that
  explains the plain gap and the burst gap. From FRED closes since 03.01.2007, never estimates.
- Panic held from earlier in a dip without a panic reading today (e.g. 31.03–02.04.2026) now says
  so on the Suggested box ("No panic reading today · fading checks 4 of 4 met · needs a 2nd day"),
  and the "why" dialog lists the four fading checks. The engine and the golden data are unchanged.

## 0.24 (11.11.2026)
- New engine rule, sharp-fall Panic: a day change of −3.00% or worse shows "Suggested: Panic" until
  the first later day at −0.25% or better. Only over No panic, Pullback and Bear grind (inside a
  panic cycle the engine's own state stays), and it does not count as panic in a dip for the
  fading and new-wave checks. Changed in `python/engine_v4.py` and `SignalEngine.kt`; new golden data:
  Panic on 8 more days in 2008–2026 (24.06.2016, 27.06.2016, 10.10.2018, 11.10.2018, 24.02.2020,
  03.09.2020, 04.09.2020, 08.09.2020); nothing else changes.
- The rule also runs on S&P 500 closes newer than the last VIX day: from FRED's close (about 03:00
  Helsinki) and from the VOO estimate on the evening of the fall ("Suggested: Panic (estimate)",
  notified at 08:00 with "(estimate)"). FRED's close confirms or drops it. Estimates never reach the
  engine's own rules or History.
- VOO's close is looked for from 16:30 New York time (23:30 Helsinki) instead of 18:00, and the
  hourly early check asks for it from then on weekday evenings (with an Alpha Vantage key).
- The "why" dialog lists the sharp-fall rule after the engine's rules, with the fall it uses.

## 0.23 (11.11.2026)
- The early check (S&P 500 only, weekday nights) runs again on time. Up to 0.22 each run queued
  the next one behind itself; when Android stopped and restarted a run, the next one was queued
  twice and the waits added up (on 11.11.2026 the check for 09.11 was waiting until 13.11). It is
  now one hourly job that downloads only from 03:30 to 10:30 Helsinki time on weekday nights, and
  only until a background check has seen that day's close. The old queue is cancelled on start.
- Opening the app no longer marks a state change, economy flag, 200-day average crossing or
  sharp fall as notified: only background checks do. On 06.11.2026 the −4.36% fall of 05.11 was
  downloaded first by the app and no notification followed.
- New notification type "Volatility curve inverted": when VIX/VIX3M reaches 1.00 (as shown), then
  again only after it has been at 0.90 or below (57 times in 2008–2026, about 3 a year). On by
  default; it never changes the suggested state, which reads panic only inside a dip.
- Settings: "Show check log" lists the last 30 background check results with their times.

## 0.22 (06.11.2026)
- The CAPE check finds ie_data.xls on shillerdata.com again. The site now links it without
  "https:" (`//img1.wsimg.com/…`), which the app didn't recognise ("Couldn't find ie_data.xls").
  Absolute, protocol-relative, relative and script-escaped links are all found; only HTTPS and
  only the file named exactly ie_data.xls. The download must be an Excel file before it is read.
- Clearer CAPE check messages: the page couldn't be loaded / loaded but no link / the file isn't
  Shiller's ie_data.xls.
- The CAPE tile shows only values from ie_data.xls: no estimate (≈) between Shiller's updates.
  After the file's newest month, Today and History show that month's value until a new file.

## 0.21 (06.11.2026)
- S&P 500 estimate from VOO while FRED's close is missing (optional Alpha Vantage key in Settings):
  FRED's last close scaled by VOO's change since that day. The Close tile says "estimate from VOO",
  the data line "(estimate)". On VOO ex-dividend days the dividend is added back and the Day change
  tile says "Ex-dividend day"; the sharp-fall rating still applies.
- Sharp-fall and 200-day average notifications also come from an estimate, with "(estimate)" in the
  title. FRED's close for the same day replaces the estimate without a second notification.
- The Suggested state, History and the engine use FRED only (no backtest change). The early check
  keeps retrying until FRED has the close.
- VOO is downloaded only when FRED and the saved VOO closes lack the expected day: at most once an
  hour and 12 times a day, plus dividends weekly (the free key allows 25 requests a day). VOO prices
  stay on the phone after the key is removed and still give estimates.
- The Alpha Vantage key is encrypted like the FRED key, in its own Keystore slot, and excluded from
  backups. Error texts hide `apikey=` and Alpha Vantage key-shaped values.

## 0.20 (20.10.2026)
- No visible changes. The History device tests pass on the phone again:
  - Chip taps ("Today", years) first scroll the page to the chip row. The test tool's scroll only
    moved the chip row, so after the page had scrolled down, the tap on "Today" landed above the
    screen and the selection stayed on the earlier year.
  - The "What happened" card and the Suggested box are compared by their full positions on the
    page. The screen-clipped bounds gave an off-screen box a size of zero.
  - The History chip row has a hidden test label (`chipRow`).

## 0.19 (20.10.2026)
- Notifications held overnight are shown at 08:00 even while the phone sleeps: an Android alarm
  (allowed while idle, may be a few minutes late) next to the WorkManager job, which stays as a
  backup. On 20.10.2026 the job waited until the phone was woken at 08:06.
- If another app removes a notification right after it is shown, "Last background check" says so
  and names the apps allowed to remove notifications. On 20.10.2026 a launcher's notification
  filter removed "Economy: Rate shock" after 0.24 s, so it never reached the notification shade.
- Settings > Test checks again 2 seconds after posting, so a notification another app removes is
  no longer reported as "Shown".
- The economy notification shows only the note of the flag that just turned on, not every
  economy note.
- Tapping a notification opens MarketWatcher.

## 0.18 (20.10.2026)
- No changes to the app. CLAUDE.md records the way of working: which Claude tool is used for
  what, the GitHub build as the default check (read with gh), local builds only to install on
  the phone or to debug, device tests on the phone over USB (no emulator), and cloning
  MarketWatcher-data at the start of each session.
- `gradle/gradle-daemon-jvm.properties` added: pins JVM 21 for the Gradle daemon.

## 0.17 (16.10.2026)
- All market data is in the app again after Git > Pull and Run, with no separate clone: the build
  downloads the files named in `market-data.properties` (commit and sha256 of each) from the
  private MarketWatcher-data repository once, with a read-only token in `local.properties`. In
  0.16 a build without a MarketWatcher-data clone next to the project silently lost the
  2007–2016 history and the CAPE file.
- A build without the data says so: a Gradle warning, and one line in History and Settings.
- "First wave fading" is now "This wave fading" (state name, its description, the "why" list
  and the VIX / VIX3M info text). Engine and golden data unchanged.
- Device tests run against a separate app, "MarketWatcher test" (`fi.marketwatcher.test`), so they
  no longer clear the everyday app's API key and settings: `connectedInstrumentedAndroidTest`.
- GitHub build: requires the data, prints a test summary on the pull request, also compiles the
  device tests, and uses current versions of the actions.

## 0.16 (16.10.2026)
- The S&P 500 close no longer waits for VIX: FRED adds it about 03:00 Helsinki time, VIX/VIX3M
  about 16:40 the next day. Price-only days update the day change, S&P 500 and Trend tiles; the
  Suggested state stays on the last day with VIX and shows its date.
- Today: "S&P 500 day change" group below the Suggested box (Close, Prev. close, Day change;
  amber at −2.00% or worse; Sharp / Very sharp / Extreme fall at −2 / −3 / −5%).
- History: Day change tile in the S&P 500 group.
- Early background check on US weekday nights at 20:30 New York time (03:30 Helsinki), S&P 500
  only, retrying hourly until 10:30 Helsinki.
- "Sharp falls" notification (once per trading day, on by default, with a Test button).
- All notifications are shown only 08:00–18:00 phone time; others are held until 08:00.
- Repository: market data moved to the private MarketWatcher-data repository; GitHub build and
  unit tests on every pull request; Python reference engine in `python/`.

## 0.15 (15.10.2026)
- Credit stress (NFCI): above 0, or at −0.300 or higher and up +0.050 in 1 week, +0.115 in 4
  weeks or +0.200 in 8 weeks (148 weeks on in 2007–2026, 7 turn-ons). The NFCI pop-up shows the
  three windows.
- History: Recovery time tile (all-time high, date it was reached again, "X years, Y months") and
  the "Ingredients of economic bubbles" card (Heikki Keskiväli, 13.12.2020).
- Today: day scroller under the past-year chart with the selected day's six price and trend tiles.

## 0.14
- Credit stress: NFCI above 0 or up 0.05 over 4 weeks, compared in thousandths.
- History: "What happened" notes for the year chips.

## Earlier
See the README for features up to 0.13 (encrypted API key, notification tests, CAPE, yield curve,
2-year yield, 30-minute download rule and more).
