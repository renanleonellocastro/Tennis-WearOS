# Quality bar

These rules apply to all production code: `core/src/main`, `app/src/main`,
`phone/src/main` and `quality/src/main`. Tests and generated files are out of scope, but
test helpers follow the same naming rules.

## Rules

1. **Short functions.** Every function body has at most 10 lines. Blank
   lines and comment lines do not count, and neither does a signature split
   over several lines. To fit, extract well named helpers; never chain
   statements or hide logic in a giant expression to cheat the count.
2. **One class per file**, the file named after it. Files of top level
   functions (a composable, `main`) hold no class.
3. **Clean architecture.** `core` is plain Kotlin with no Android: the
   rules of tennis, the sessions, the report, the share link and the actions
   of every screen. It reaches the watch only through ports
   (`ExercisePort`, `HapticsPort`, `PhonePort`, `SettingsStore`,
   `MatchStore`, `TimeSource`). `app` draws the screens and implements the
   ports. A screen never decides anything: it calls an action and draws the
   result.
4. **All of SOLID**: single responsibility for each class and function;
   new screens arrive as a new entry of `ScreenRoutes`, new texts as a new
   entry of `Labels`; small interfaces; dependencies passed in at the edge.
5. **Meaningful names**, booleans that read as predicates, no magic numbers
   or strings (text the player sees always comes from the string
   resources), no dead or commented out code, no duplicated logic.
6. **Comments explain why**, never what.

## How `make check` enforces it

`make check` runs, in this order:

1. `make strings-check`: the string files are exactly what the import from
   the Garmin catalogs writes.
2. `make gate`: the `quality` module checks the 10 line limit and one class
   per file over the four production folders. There is no baseline and no
   exception list.
3. `make lint`: Android lint with warnings as errors. Only the checks for
   newer library versions are off, because versions are pinned on purpose.
4. `make test`:
   * `core`: JUnit 5 tests at **100% line and branch** coverage (Kover),
     including the viewer contract test.
   * `quality`: the gate's own tests at **100% line and branch** coverage.
   * `app`: Robolectric tests at **100% line** coverage. Branches are not
     counted in the app, because Compose adds branches of its own that no
     test can reach; every decision lives in `core`, where branches are
     counted. The `health` package (Health Services and the foreground
     service) needs a real watch or emulator, so the end to end suite covers
     it instead.
   * `phone`: Robolectric tests at **100% line** coverage, with a fake Health
     Connect. The `health` package (the Health Connect adapter) needs a phone
     with Health Connect, so the phone end to end suite covers it.
5. `make build`: the debug and the minified release builds of both apps.

CI runs `make check` and the end to end suite on a Wear OS emulator on every
pull request.
