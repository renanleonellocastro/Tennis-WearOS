# Release checklist for 1.0.0

What only the owner can do before Tennis for Wear OS is published on Google
Play. Everything else is done and checked on the emulator; the results are
in [TESTING.md](TESTING.md).

## 1. Google Play developer account

* [ ] Create the account in the [Play Console](https://play.google.com/console)
      (one time fee of US$ 25) and verify the identity.
* [ ] A new personal account must run a **closed test with at least 12
      testers for 14 days in a row** before production. Plan for it.

## 2. Signing key

* [ ] Create an upload key and keep it outside the repository (never commit
      it; `*.jks` and `keystore.properties` are ignored):

      keytool -genkeypair -v -keystore ~/keys/tennis-upload.jks -alias upload \
          -keyalg RSA -keysize 4096 -validity 10000

* [ ] Let Play App Signing hold the app signing key (the default).
* [ ] Build the bundle signed with the upload key: in Android Studio,
      Build, Generate Signed App Bundle, or add a local signing config that
      reads `keystore.properties`. Then `./gradlew :app:bundleRelease`.

## 3. Test on a real watch

Install with `./gradlew :app:installRelease` (signed) or `installDebug`
with adb debugging on. These are the points the emulator cannot show:

* [ ] **Vibration**: a different buzz for a point, a fault, an undo, a game,
      a set, a change of ends and the end of the match.
* [ ] **Heart rate**: shown next to the clock and on the **BODY** page, with
      calories.
* [ ] **Steps and distance**: close to the change of the daily count.
* [ ] **Screen off**: let the screen turn off in the middle of a game;
      heart rate keeps arriving and the notice of the match opens it again.
* [ ] **GPS** outdoors: with GPS on in the setup, the report has a court
      map.
* [ ] **Extra buttons** (watches that have them): the first logs a fault,
      the second undoes.
* [ ] **Open on phone**: the report opens in the browser of the paired
      phone. **Show QR code** opens it from another phone.
* [ ] **Resume**: force stop the app in the middle of a match, open it
      again and tap **Resume match**.

* [ ] **Save to Health Connect**: with the phone app installed
      (`./gradlew :phone:installRelease`), the phone asks for permission
      once and the match shows in Health Connect as a tennis exercise with
      laps, route (GPS on), heart rate, calories, steps and distance.

## 4. Store listing

* [ ] Copy the texts and images from [STORE_LISTING.md](STORE_LISTING.md).
* [ ] Fill the data safety form and the health permissions declaration as
      written there.
* [ ] Upload the phone app bundle (`./gradlew :phone:bundleRelease`) to the
      same listing as the watch app (same application id), and fill the
      Health Connect declaration for its six write permissions, as written
      in STORE_LISTING.md.
* [ ] Content rating questionnaire: no user content, no ads.
* [ ] Upload the bundle to the closed test track, add the testers, and
      after 14 days promote it to production.

## 5. After publishing

* [ ] Add the Google Play badge and link to the README.
* [ ] Tag `v1.0.0` and move the Unreleased notes of the CHANGELOG under it.
