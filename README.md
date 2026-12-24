# English Skill Lab

A modern Android Compose app for English syntax and lexical knowledge practice.

## Features

- 50 syntactic knowledge questions
- 50 lexical knowledge questions
- Configurable 10, 25, 50, or 100-question tests
- User name and English-level profile
- Local test history and score tracking
- Reference-material index
- Modern Material 3 interface
- Adaptive Android app icon

## Requirements

- Android Studio / Android SDK 35
- JDK 17
- Android device or emulator on Android 8.0 (API 26) or newer

## Build

Open this folder in Android Studio, allow Gradle sync, then run the `app` configuration.

To generate a debug APK from the command line:

```powershell
.\gradlew assembleDebug
```

The `Build Android APK` GitHub Actions workflow builds a debug APK on pushes
to `main` and can be started manually from the **Actions** tab. Download
`EnglishSkillLab-debug-apk` from the completed workflow run's artifacts.

The same workflow publishes the responsive browser practice site to GitHub Pages
on pushes to `main` and manual runs. The site includes a short interactive quiz,
learning references, locally saved progress, and an Android APK download.
Enable GitHub Pages with **GitHub Actions** as its build and deployment source
in the repository's **Settings → Pages** if Pages has not been enabled before.
