# LEXIMUM Android Studio project

## Open in Android Studio
1. Extract this ZIP.
2. Android Studio → Open → select the `LEXIMUM_Android_Studio` folder.
3. Use JDK 17 (Android Studio's bundled JBR 17/21 is suitable; Gradle 8.9 and AGP 8.7.3 require a compatible JDK).
4. Allow Gradle sync to finish.
5. Run the `app` configuration on an emulator or Android phone.

## Build APK locally
From the project root:
```bash
gradle assembleDebug
```
APK output:
`app/build/outputs/apk/debug/app-debug.apk`

## Build APK on GitHub
Push the extracted project to a GitHub repository's `main` branch, then open Actions → Build APK. Download the artifact named `LEXIMUM-debug-apk` after a successful run.

## Included in this starter
- Kotlin + Jetpack Compose Android app
- Light/dark theme toggle
- Home, tests, education, library, lessons, AI placeholder, daily task, competitions and profile screens
- Interactive sample quiz with scoring and explanations
- GitHub Actions APK workflow

## Important scope notes
This is a working starter/MVP structure, not a production-connected platform yet. Firebase authentication/database, secure founder-only admin permissions, live AI, uploaded PDF/media content, online competitions, and real user statistics require backend configuration and credentials. Never put private API keys in the Android app or public repository.
