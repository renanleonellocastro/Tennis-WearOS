# Developer entry points. Requires JDK 17 or later and Node 22 or later; the
# Android SDK is needed from the app module on (see CONTRIBUTING.md).

GRADLE ?= ./gradlew
GRADLE_FLAGS ?= --console=plain

.PHONY: help check test gate test-core test-quality clean

help:
	@echo "Targets:"
	@echo "  check         Run every local quality gate (see docs/QUALITY.md)"
	@echo "  test          Unit and integration tests at 100% line and branch coverage"
	@echo "  gate          Function length and one class per file gate"
	@echo "  clean         Remove build output"

# The core: rules of tennis, sessions, report and share link, with the viewer contract test.
test-core:
	$(GRADLE) $(GRADLE_FLAGS) :core:test :core:koverVerify

# The code rules gate and its own tests.
test-quality:
	$(GRADLE) $(GRADLE_FLAGS) :quality:test :quality:koverVerify

test: test-core test-quality

gate:
	$(GRADLE) $(GRADLE_FLAGS) :quality:run

check: gate test

clean:
	$(GRADLE) $(GRADLE_FLAGS) clean
