# Developer entry points. Needs JDK 17, Node 22 or later, Python 3 and the
# Android SDK (see CONTRIBUTING.md). The end to end suite and the screenshots
# also need a running Wear OS emulator or a watch on adb.

GRADLE ?= ./gradlew
GRADLE_FLAGS ?= --console=plain

.PHONY: help check test gate strings strings-check lint build test-core test-quality test-app test-phone e2e e2e-phone screenshots store-graphics clean

help:
	@echo "Targets:"
	@echo "  check           Every local gate: strings, code rules, lint, tests at full coverage, builds"
	@echo "  test            Unit and integration tests at 100% coverage (core, gate, app)"
	@echo "  e2e             End to end tests on a running Wear OS emulator or watch"
	@echo "  e2e-phone       End to end tests of the phone app on a running Android 14+ emulator or phone"
	@echo "  screenshots     Screens in English and Portuguese into docs/images (needs an emulator)"
	@echo "  store-graphics  Google Play images into docs/store from docs/images"
	@echo "  strings         Rebuild the string files from the Garmin app's catalogs"
	@echo "  clean           Remove build output"

# The string files come from the Garmin app at the viewer commit pinned in build.gradle.kts.
strings:
	$(GRADLE) $(GRADLE_FLAGS) -q :viewerCheckout
	python3 scripts/import_garmin_strings.py build/viewer

strings-check: strings
	git diff --exit-code -- app/src/main/res

gate:
	$(GRADLE) $(GRADLE_FLAGS) :quality:run

lint:
	$(GRADLE) $(GRADLE_FLAGS) :app:lintDebug :phone:lintDebug

build:
	$(GRADLE) $(GRADLE_FLAGS) :app:assembleDebug :app:assembleRelease :phone:assembleDebug :phone:assembleRelease

# The core: rules of tennis, sessions, report and share link, with the viewer contract test.
test-core:
	$(GRADLE) $(GRADLE_FLAGS) :core:test :core:koverVerify

# The code rules gate and its own tests.
test-quality:
	$(GRADLE) $(GRADLE_FLAGS) :quality:test :quality:koverVerify

# The screens on Robolectric, with the real Android storage and vibration.
test-app:
	$(GRADLE) $(GRADLE_FLAGS) :app:testDebugUnitTest :app:koverVerifyApp

# The phone app on Robolectric, with a fake Health Connect.
test-phone:
	$(GRADLE) $(GRADLE_FLAGS) :phone:testDebugUnitTest :phone:koverVerifyPhone

test: test-core test-quality test-app test-phone

check: strings-check gate lint test build

e2e:
	$(GRADLE) $(GRADLE_FLAGS) :app:connectedDebugAndroidTest

# Health Connect is part of the system from Android 14 (API 34).
e2e-phone:
	$(GRADLE) $(GRADLE_FLAGS) :phone:connectedDebugAndroidTest

screenshots:
	sh scripts/screenshots.sh

store-graphics:
	python3 scripts/store_graphics.py

clean:
	$(GRADLE) $(GRADLE_FLAGS) clean
