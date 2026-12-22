<div align="center">

<img src="docs/store/icon-512.png" alt="Tennis logo" width="96"/>

# 🎾 Tennis for Wear OS

**Score, point endings and match stats for your tennis, on Wear OS watches.**

Keep the score on your wrist with one tap per point, note how every point
ended, record heart rate and GPS, then open a full visual report of the
match on your phone and share it with your opponent.

[![CI](https://github.com/renanleonellocastro/Tennis-WearOS/actions/workflows/ci.yml/badge.svg)](../../actions/workflows/ci.yml)
[![License: MIT](https://img.shields.io/badge/License-MIT-ffaa00.svg)](LICENSE)
[![Wear OS](https://img.shields.io/badge/Wear%20OS-3%20or%20newer-4285f4)](https://wearos.google.com/)
[![Coverage](https://img.shields.io/badge/coverage-100%25-aaff00)](docs/QUALITY.md)
[![Languages](https://img.shields.io/badge/languages-6-ff5500)](#-languages)
[![Web report](https://img.shields.io/badge/web%20report-open-aaff00)](https://renanleonellocastro.github.io/Tennis/)
[![Garmin version](https://img.shields.io/badge/also%20on-Garmin-007cc3)](https://github.com/renanleonellocastro/Tennis)

<img src="docs/store/feature-en.png" alt="Tennis: score and match stats on Wear OS" width="820"/>

[Screenshots](#-screenshots) •
[Features](#-features) •
[Your stats](#-get-your-stats) •
[Requirements](#-requirements) •
[Controls](#-controls) •
[Build](#-build-from-source) •
[Data and privacy](#-data-and-privacy)

</div>

---

## 📷 Screenshots

<div align="center">

| Live score | How it ended | Where it went | Match menu | Final score |
|:---:|:---:|:---:|:---:|:---:|
| <img src="docs/images/en/03-match.png" width="150"/> | <img src="docs/images/en/04-ending.png" width="150"/> | <img src="docs/images/en/05-out-side.png" width="150"/> | <img src="docs/images/en/06-match-menu.png" width="150"/> | <img src="docs/images/en/07-final.png" width="150"/> |

| Serve stats | Tags | Share | QR code | Practice |
|:---:|:---:|:---:|:---:|:---:|
| <img src="docs/images/en/09-report-serve.png" width="150"/> | <img src="docs/images/en/10-tags.png" width="150"/> | <img src="docs/images/en/11-share.png" width="150"/> | <img src="docs/images/en/12-code.png" width="150"/> | <img src="docs/images/en/13-practice.png" width="150"/> |

<sub>Wear OS large round emulator, in English, with a made up match. The same screens in Portuguese are in <a href="docs/images/pt">docs/images/pt</a>.</sub>

</div>

## ✨ Features

- 🎾 **Live scoring**: tap the left half for your point, the right half
  for the opponent's. Game points in large digits, the sets above and a
  ball over the server, with a **2** on a second serve.
- 🟩 **Mini court**: between the scores, the quarter the server stands in
  (deuce or ad side) and the end each player is on.
- ⚡ **Endings in one tap**: in detailed mode the next screen asks how the
  point ended: **Out**, **Net**, **Winner**, and **Ace** when the winner
  served, each with the player who hit the last ball.
- 📍 **Where the ball went**: after **Out**, one more tap says long, wide
  left, wide right or own side, seen by the player who hit it.
- 🎯 **Serve faults with one tap**: the first **FAULT** marks a second
  serve, the second one is a double fault and the point goes to the
  receiver.
- 🏆 **Five formats**: best of 3 sets, 2 sets plus a 10 point match tie
  break, 1 set, pro set to 8 games, or a tie break only. No advantage is a
  switch.
- 🔔 **Big moments**: **BREAK POINT**, **SET POINT** and **MATCH POINT**
  labels in the color of the player who holds them, a notice at each game
  and set, **Change ends** until the next entry, and a different vibration
  for a point, a fault, an undo and a game.
- ↩️ **Undo and fix**: a swipe to the right (or **UNDO**) takes back the
  last entry; the menu can undo a game or give one to either player. A
  match cut short by the app closing can be resumed.
- 📊 **Stats on the watch**: score, serve, point endings, pressure, time and
  body pages for both players, right after the match.
- 🏋️ **Practice mode**: count hits and misses in blocks, with the success
  rate of the open block on screen and of each block in the summary.
- ❤️ **Health Services**: heart rate, calories, steps, distance and
  optional GPS, recorded as a tennis exercise, also with the screen off.
- 💚 **Health Connect**: one tap saves the match or the practice on the
  phone as a tennis exercise, with one lap per set or block, the route, heart
  rate, calories, steps and distance, through the small Tennis phone app.
- 🗺️ **Web report**: the same free report as the Garmin app, with more
  than 20 cards, opened on your phone with one tap.
- 🌍 **6 languages** following the watch: English, Português, Español,
  Français, Deutsch, Italiano.

## 📈 Get your stats

There is no file to export. At the end of a match:

1. Tap **Save**, pick the surface and the type of match if you like, and
   tap **Save** again.
2. Tap **Open on phone**: the report opens in the browser of the paired
   phone. No phone nearby? **Show QR code** shows the link as a code that
   any phone camera can open.
3. On the phone, type the names of the players if you like and share the
   link with your opponent. It opens in any browser, with no app.

To keep the match with your other workouts, tap **Save to Health Connect**
on the same screen. The Tennis app on the phone opens and saves it as a
tennis exercise in Health Connect, where the other health apps you allow can
read it (see [Health Connect](#-health-connect)).

The link is the same one the
[web report](https://renanleonellocastro.github.io/Tennis/) makes for the
Garmin app, so both apps share one report. **Last report** on the home
screen opens the link of the last saved match again.

## 🎮 Controls

| What you want | How |
|---|---|
| Point for me | Tap the left half |
| Point for the opponent | Tap the right half |
| Serve fault | Tap **FAULT**, or the first extra button |
| Undo | Swipe to the right, tap **UNDO**, or the second extra button |
| Match menu (pause, fix the score, end) | Tap **MORE** |
| Scroll a list | Swipe, or turn the crown or bezel |

The full guide is in [docs/USER_GUIDE.md](docs/USER_GUIDE.md).

## ⌚ Requirements

**Watch: Wear OS 3 or newer** (Android 11, API 30, and up), round or square.

Some of the oldest watches that run it:

* Samsung Galaxy Watch4 and Galaxy Watch4 Classic (2021) and every later
  Galaxy Watch
* Google Pixel Watch (2022) and every later Pixel Watch
* Fossil Gen 6, Mobvoi TicWatch Pro 3 GPS, TicWatch Pro 3 Ultra and
  TicWatch E3, once updated to Wear OS 3
* TicWatch Pro 5, OnePlus Watch 2 and the other Wear OS 3, 4, 5 and 6 watches

Why not Wear OS 2: heart rate, calories, steps, distance and GPS come from
Health Services, the battery friendly exercise service of Wear OS, which
exists only on Wear OS 3 and newer. Wear OS 2 watches that never got Wear OS 3
(such as the Fossil Gen 5 or the TicWatch E2) cannot install the app.

Heart rate, steps and GPS are used when the watch has them; without them the
app still keeps the score. The app is small (no ads, no analytics, no
network) and runs well on the older watches above. Version 1 is for singles.

**Phone**: the watch opens the report in the browser of the paired Android
phone. With any other phone, scan the QR code that the watch shows. The
report runs in any recent browser. Saving to Health Connect needs the Tennis
phone app on an Android 9 or newer phone; Health Connect is part of Android
14 and newer, and an app from Google Play on Android 9 to 13.

## 💚 Health Connect

Health Connect lives on the phone, not on the watch: Google's guidance is
that a Wear OS app records the workout with Health Services and writes it to
Health Connect from its phone app. So the repository has a second, small app
in `phone/`, with no screens of its own beyond a status line:

1. On the watch, after saving, tap **Save to Health Connect**. The watch
   opens a `tenniswear://` link on the paired phone, carrying the workout
   compressed (the same way as the report link, but with the GPS positions,
   so it only goes to your own phone).
2. The Tennis phone app asks once for permission to write exercise, route,
   heart rate, calories, steps and distance, then saves:
   * a **tennis exercise** named after the score, with the surface and the
     kind of match as notes and **one lap per set** (one per block in a
     practice),
   * the **route**, when GPS was on,
   * the **heart rate** samples and the **calories, steps and distance**
     totals.
3. Saving the same match again replaces it instead of adding a copy, so
   **Last report** can send it again after you install the phone app.

The phone app only writes; it never reads your health data. If it is not
installed, the watch shows **Check your phone** and nothing happens there.

## 🌍 Languages

| | Language | |
|---|---|---|
| 🇺🇸 | English | default |
| 🇧🇷 | Português | |
| 🇪🇸 | Español | |
| 🇫🇷 | Français | |
| 🇩🇪 | Deutsch | |
| 🇮🇹 | Italiano | |

The app follows the watch language, with the same texts as the Garmin app.
The web report speaks English and Brazilian Portuguese.

## 🔒 Data and privacy

- **No accounts, no ads, no tracking.** The app has no internet permission.
- **Your data stays yours.** The match in progress lives on the watch and
  is never backed up to the cloud. A saved match lives only inside its
  report link.
- **The report runs in your browser.** The link carries the report itself,
  after the `#`, which browsers never send to a server. Court positions in
  a link are in meters relative to the court, never GPS coordinates.
- **Health Connect**: only when you tap **Save to Health Connect**, and
  only to write. The phone app has no internet permission either.
- **Permissions**: body sensors and physical activity for heart rate,
  calories and steps; location only to draw where you stood when GPS is on
  in the setup; notifications for the notice that a match is recording.
  Saying no to any of them still lets you keep score.
- **GPS is approximate.** A watch GPS is off by 3 to 5 meters, so the court
  map shows regions, not exact spots.

## 📖 Documentation

* [User guide](docs/USER_GUIDE.md): a match, a practice, the menus and
  the report.
* [Quality bar](docs/QUALITY.md) and [testing](docs/TESTING.md): the
  rules every change follows and how they are checked.
* [Store listing](docs/STORE_LISTING.md) and
  [release checklist](docs/RELEASE_CHECKLIST.md): the Google Play texts and
  the publishing steps.

## 🛠 Build from source

You need JDK 17, the Android SDK, Node 22 or later and Python 3. The one
time setup is in [CONTRIBUTING.md](CONTRIBUTING.md).

```bash
make check         # every local gate: strings, code rules, lint, tests at 100% coverage, builds
make test          # unit and integration tests
make e2e           # end to end tests on a running Wear OS emulator or watch
make e2e-phone     # the phone app with the real Health Connect, on an Android 14+ emulator
make screenshots   # the screens in English and Portuguese, into docs/images
```

To try it on a watch with adb debugging on, run `./gradlew :app:installDebug`;
for the phone app, `./gradlew :phone:installDebug` on the paired phone.

Project layout:

* `core/`: everything that is not Android, in plain Kotlin: the rules of
  tennis, statistics, the match and practice sessions, the report pages,
  the share link and the actions of every screen
* `app/`: the Wear OS app: Compose screens over the core, and the adapters
  to Health Services, storage, vibration and the paired phone
* `phone/`: the small phone app that saves a workout in Health Connect
* `quality/`: the code rules gate (functions of at most 10 lines, one class
  per file)
* `tests/viewer/`: the contract test that reads the watch's link with the
  web viewer's own JavaScript
* `scripts/`: string import from the Garmin app, screenshots and store
  images

## 🤝 Contributing

Ideas and feedback are welcome: open an
[issue](https://github.com/renanleonellocastro/Tennis-WearOS/issues). To
change the code, read [CONTRIBUTING.md](CONTRIBUTING.md) first. Every change
passes `make check`; the bar is in [docs/QUALITY.md](docs/QUALITY.md).

## 👨‍👩‍👧 Same family as Tennis for Garmin

This is the Wear OS sibling of
[Tennis](https://github.com/renanleonellocastro/Tennis) for Garmin watches:
the same rules, the same point log, the same texts and the same web report.

## 📄 License

[MIT](LICENSE). Free to use, modify and distribute. If it helps your game,
a ⭐ on the repo is a nice way to say thanks.

<sub>Wear OS, Google Play, Pixel and Android are trademarks of Google LLC. Galaxy Watch is a trademark of Samsung Electronics. Garmin is a trademark of Garmin Ltd. This project is not affiliated with any of them.</sub>
