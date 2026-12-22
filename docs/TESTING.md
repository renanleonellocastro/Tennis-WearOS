# Testing

Three levels, all automated.

## Unit tests (`make test`)

* **core** (JUnit 5): the scoring engine against the rules of every format,
  the statistics, the score fixes, practice blocks, the sessions with a fake
  clock and store, the stored match codec, the scoreboard texts, the report
  pages, the share link encoding (JSON text, deflate, base64url, column
  deltas, half even rounding, the court fit) and the actions of every screen
  through `TennisFlow` with fake ports.
* **quality**: the gate's scanner and rules on small code samples.

## Integration tests (`make test`)

* **Viewer contract** (`ViewerContractTest`): a match and a practice are
  encoded by the watch, then the web viewer's own `share.js` and `model.js`
  (fetched at the commit pinned in `build.gradle.kts`) decode the link
  through Node. The test checks that the viewer writes back the very same
  JSON text, and reads the right score, winner, points, blocks, heart rate
  and court track. The compressed bytes can differ between zlib builds, so
  the JSON text is the contract.
* **Screens** (Robolectric, `app/src/test`): the real app with fake Health
  Services, phone and clock, on a 192 dp round watch: setup, scoring by the
  halves, faults, undo by button, back and swipe, the menus, fixing the
  score, ending, saving with tags, sharing, the QR code and the too long
  message, the statistics pages, discarding, practice, the extra buttons,
  resuming a stored match, the stored settings, vibration and Portuguese.

## End to end (`make e2e`)

`WatchJourneyTest` runs on a Wear OS emulator or a watch, with the real
Health Services: a detailed match from setup to the share link (endings,
out side, ace, double fault, menu, end, statistics, tags, share, QR code)
and a practice with two blocks. CI runs it on two Wear OS emulators: API 30
(Wear OS 3, the lowest version the app supports) and API 33. Locally it
passes on the `wearos_large_round` emulator at API 30 and API 34 (Wear OS 5).

With `-e screenshots true` the same suite saves each screen;
`make screenshots` runs it in English and Portuguese and pulls the images
into `docs/images`.

`HealthConnectJourneyTest` (`make e2e-phone`) runs the phone app on an
Android 14 or newer emulator with the real Health Connect: it opens a workout
link as the watch does, then reads back the tennis exercise, its laps and
route, the heart rate and the steps, and checks that saving twice keeps one
copy. CI runs it on an API 35 phone emulator. The watch suite checks the
other half: after a real match, **Save to Health Connect** sends a workout
link that holds the match and its laps.

## What only a real watch shows

See [RELEASE_CHECKLIST.md](RELEASE_CHECKLIST.md): vibration patterns, heart
rate and GPS outdoors, the extra buttons, the screen turning off during a
match, and opening the link on a paired phone.
