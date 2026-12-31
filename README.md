# My Physique

Offline-first Android workout tracker for bodyweight home training.

## Features
- Three-day bodyweight training plan
- Exercise check-offs and workout completion
- Rest timer
- Offline progress measurements stored on-device
- Dark charcoal and deep-green interface

## Build APK
Pushes to `main` trigger `.github/workflows/android.yml`. GitHub Actions builds a debug APK and uploads it as a downloadable workflow artifact.

## Local build
Open in Android Studio with JDK 17 and Android SDK 35, then run `app`, or run `gradle assembleDebug` with a configured Android SDK.
