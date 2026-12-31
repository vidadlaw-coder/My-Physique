# AURA

AURA is an offline-first Android lifestyle companion for home training, body progress, nutrition, daily routines and reading.

## Current features
- Three-day bodyweight training plan with guided session and rest timer
- Body measurements and editable weight goal
- Weekly low-cost meal plan
- Daily routine checklist
- Reading library and legal public-domain PDF links
- Beginner bar-exam study roadmap
- Persian RTL dark interface with a custom green AURA identity

## Build APK
Pushes to `main` trigger `.github/workflows/android.yml`. GitHub Actions builds a debug APK and uploads it as a downloadable workflow artifact.

## Local build
Open in Android Studio with JDK 17 and Android SDK 35, then run `app`, or run `gradle assembleDebug` with a configured Android SDK.

The Android application ID remains `com.myphysique.app` to preserve compatibility with existing installs and on-device app data.