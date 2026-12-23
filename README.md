# My Budget

HTML prototype and native Android project.

## Native Android

The Android project is under `app/` with Kotlin, Jetpack Compose, Room, Hilt and Navigation Compose foundations.

Personal financial data is local. Firebase is not configured. CameraX and ML Kit dependencies are included in the Gradle model, but physical OCR and SMS behavior require Android SDK/build verification and device testing.

## Build

Android Studio with JDK 17 and Android SDK 35 is required.

1. Open the repository in Android Studio.
2. Allow Gradle to download the wrapper and dependencies.
3. Build `app-debug` or run `gradlew assembleDebug`.
4. The APK will be created at `app/build/outputs/apk/debug/app-debug.apk`.

This environment does not contain Java, Gradle, Android SDK or a wrapper JAR, so the APK build was not executed here.