#!/bin/sh
# Takes the screenshots of docs/images from a running Wear OS emulator (or a
# watch on adb), in English and in Portuguese, by running the end to end test
# with screenshots=true. Each run writes the same file names, so no old
# screen is left behind. Usage: sh scripts/screenshots.sh [extra output folder]
set -eu

PACKAGE=io.github.renanleonellocastro.tennis.wear
RUNNER=$PACKAGE.test/androidx.test.runner.AndroidJUnitRunner
TEST=$PACKAGE.WatchJourneyTest
OUTPUT=docs/images
EXTRA=${1:-}

./gradlew --console=plain -q :app:installDebug :app:installDebugAndroidTest
adb shell svc power stayon true
adb shell input keyevent KEYCODE_WAKEUP

for LANGUAGE in en pt; do
    adb shell cmd locale set-app-locales "$PACKAGE" --locales "$LANGUAGE"
    adb shell am instrument -w -e screenshots true -e class "$TEST" "$RUNNER"
    mkdir -p "$OUTPUT/$LANGUAGE"
    adb pull "/sdcard/Android/data/$PACKAGE/files/screens/." "$OUTPUT/$LANGUAGE/"
    if [ -n "$EXTRA" ]; then
        mkdir -p "$EXTRA/$LANGUAGE"
        cp "$OUTPUT/$LANGUAGE"/*.png "$EXTRA/$LANGUAGE/"
    fi
done
adb shell cmd locale set-app-locales "$PACKAGE" --locales ""
