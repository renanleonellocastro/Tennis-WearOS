# Contributing to Tennis for Wear OS

Thanks for your interest! If anything in this guide does not work for you,
open an issue: fixing the developer experience is a contribution too.

## Getting set up

1. **JDK 17.** Any distribution. Gradle uses it through `JAVA_HOME`.
2. **Android SDK** with `platforms;android-35`, `build-tools;35.0.0`,
   `platform-tools` and, for the end to end tests, `emulator` and a Wear OS
   image such as `system-images;android-34;android-wear;arm64-v8a` (or
   `x86_64` on Intel). Android Studio installs them, or the command line
   tools:

   ```bash
   sdkmanager "platforms;android-35" "build-tools;35.0.0" "platform-tools" "emulator" \
       "system-images;android-34;android-wear;arm64-v8a"
   ```

   Then point Gradle at it with `ANDROID_HOME` or a `local.properties` file
   (`sdk.dir=/path/to/sdk`, kept out of git).
3. **Node 22 or later**: the viewer contract test runs the web viewer's
   JavaScript.
4. **Python 3**: the string import script. The store image script also
   needs the Pillow package.
5. **Run the gates**: `make check`.

For the end to end tests, create a round Wear OS emulator and start it:

```bash
avdmanager create avd -n tennis_round -k "system-images;android-34;android-wear;arm64-v8a" -d wearos_large_round
emulator -avd tennis_round &
make e2e
```

## Project layout

| Path | What lives there |
|---|---|
| `core/src/main/kotlin/.../core/model` | Match format, players, endings, out sides, the packed point entry and the setup word |
| `core/.../engine` | The scoring engine: state and statistics replayed from the point log, and the score fixes |
| `core/.../practice` | Practice blocks |
| `core/.../session` | Match and practice sessions, the activity clock and recorder, the stored match |
| `core/.../share` | The snapshot and the share link of the web report, and the court fit of the GPS track |
| `core/.../flow` | What the screens show: the scoreboard, the steps of a detailed point, the notices |
| `core/.../report` | The pages of the statistics on the watch |
| `core/.../app` | The actions of every screen and the ports to the watch (`TennisFlow` is the entry point) |
| `app/src/main/kotlin/.../wear/ui` | Compose screens, one folder per area, and the shared components in `common` |
| `app/.../wear/health` | Health Services and the foreground service (covered by the end to end suite) |
| `app/.../wear/device`, `app/.../wear/storage` | Clock, vibration, the paired phone and the stored settings and match |
| `app/src/test` | Robolectric tests of the screens and adapters |
| `app/src/androidTest` | The end to end suite on an emulator or a watch, which also takes the screenshots |
| `core/.../workout` | The workout of a session and its `tenniswear://` link to the phone app |
| `phone/src/main/kotlin/.../phone` | The phone app: the save screen and the privacy screen |
| `phone/.../phone/save` | The save flow and the Health Connect records of a workout |
| `phone/.../phone/health` | The Health Connect adapter (covered by the phone end to end suite) |
| `quality/` | The code rules gate and its tests |
| `tests/viewer/` | The script that reads a watch link with the web viewer's code |
| `scripts/` | String import, screenshots and store images |

## Changing text

The texts shared with the Garmin app come from its catalogs; do not edit
`app/src/main/res/values*/strings.xml` by hand.

1. A text of both apps: change it in the Tennis repository, move
   `viewerCommit` in `build.gradle.kts` to that commit and run
   `make strings`.
2. A text only this app has: edit `scripts/wear_strings.json` (all six
   languages) and run `make strings`.
3. A new shared text: add its Android name and Garmin id to
   `scripts/garmin_string_ids.json`.

`make check` fails when the string files are not what the script writes.

## Before you open a pull request

* `make check` passes: strings, code rules, lint, tests at full coverage
  and both builds.
* With an emulator running, `make e2e` passes. CI runs it too.
* Screens changed? Run `make screenshots` and `make store-graphics` and
  commit the new images.
* The rules are in [docs/QUALITY.md](docs/QUALITY.md) and the test
  strategy in [docs/TESTING.md](docs/TESTING.md).
