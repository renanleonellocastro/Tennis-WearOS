# Changelog

All notable changes to this project are documented in this file.
The format follows [Keep a Changelog](https://keepachangelog.com/en/1.1.0/)
and the project adheres to [Semantic Versioning](https://semver.org/).

## [Unreleased]

The first version of Tennis for Wear OS, a port of
[Tennis](https://github.com/renanleonellocastro/Tennis) for Garmin watches.
It is not published on Google Play yet (see
[docs/RELEASE_CHECKLIST.md](docs/RELEASE_CHECKLIST.md)).

* Scoring with every rule of the Garmin app: five formats, no advantage,
  tie breaks, match tie break, change of ends, serve faults and double
  faults, undo, fix the score by games, and a match resumed after the app
  closes.
* Detailed points: ace, winner, net and out, with the out side (long, wide
  left, wide right, own side) seen by the player who hit it.
* Practice mode with hits and misses in blocks.
* Parity with the Garmin app: a mini court with the serve side and the end
  of each player, a **2** on the serve ball during a second serve, **Change
  ends** kept until the next entry and the other notices shown for 4
  seconds, the point at stake in the color of its holder, an amber score
  while paused, a vibration when a tap ends a pause, the game notice after a
  score fix, the hitter of the last ball under each ending and in the out
  question, **Saved!** and **Discarded** messages, a confirmation before
  discarding a stored match, the success rate of the open practice block,
  no GPS row on watches without GPS, and an **About** screen with the
  version.
* Statistics on the watch: score, serve, point endings, pressure, time and
  body pages.
* Health Services: heart rate, calories, steps, distance and optional GPS in
  a tennis exercise, kept alive by a foreground service.
* The share link of the web report, the same JSON text the viewer of the
  Garmin app writes, opened on the paired phone or shown as a QR code.
* Health Connect: **Save to Health Connect** sends the match or practice to
  a small phone app (`phone/`) that saves it as a tennis exercise with one
  lap per set or block, the route, heart rate, calories, steps and distance.
* Targets Android 15 (API 35), the level Google Play asks of new Wear OS apps
  from August 31 2026, and still runs on Wear OS 3 (API 30); the end to end
  suite runs at both ends.
* Six languages with the texts of the Garmin app: English, Portuguese,
  Spanish, French, German and Italian.
* Quality: 100% line and branch coverage of the core and the code rules
  gate, 100% line coverage of the app, lint with warnings as errors, a
  contract test against the web viewer and an end to end suite on a Wear OS
  emulator, all in CI.
