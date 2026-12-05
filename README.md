# Vitalia.ai for Android

Vitalia.ai is an Android app in development that aims to make packaged food labels easier to understand. Users will be able to scan a product's barcode and see its ingredients, nutrition information, and a score personalized to their dietary preferences and health profile.

This repository is a native Android port of the earlier [Vitalia.ai React Native project](https://github.com/codewizard-2004/Vitalia.ai). The port was started to address concerns encountered with the earlier app, including application size, performance, and permission handling. It uses Kotlin and Jetpack Compose to build an Android-focused experience.

## Current status

The project is in the UI and integration stage. Screens use sample products, scores, profile information, and local UI state; they do not yet provide personalized analysis.

- **App flow:** welcome, sign-in, sign-up, two onboarding screens, home, search, profile, and product details have dark and light UI designs.
- **Product discovery:** home and search show sample data. Product details contain example ingredient and nutrition information for one sample product.
- **Scanner:** CameraX displays a live camera preview after permission is granted. The scanner also provides a gallery picker and image preview. Barcode recognition and product lookup are not connected yet.
- **Accounts and data:** authentication, profile persistence, AI analysis, and backend integration are still to be implemented. Form actions and other account controls currently serve the UI prototype.
- **Appearance:** the app temporarily defaults to light mode during development. A theme selection made in Profile is saved. The intended default after light-mode development is to follow the device appearance unless the user chooses a theme.

The earlier React Native project's README describes a wider product vision, including cosmetics and multilingual support. Those capabilities are not established features of this Android port.

## Technology

- **Language:** Kotlin
- **UI:** Jetpack Compose and Material 3
- **Camera preview:** Android CameraX
- **Build:** Gradle with Kotlin DSL and a version catalog
- **Android:** minimum API 26; compile and target API 37

The Gradle wrapper version, plugin versions, and dependencies are defined in the repository's Gradle configuration. The Android app module and application ID are `app` and `ai.vitalia.android`, respectively.

## Getting started

1. Install Android Studio with an Android SDK matching the project's compile SDK, and set up an Android emulator or device running API 26 or newer. A physical device is useful for the camera preview.
2. Clone this repository and open its root folder in Android Studio.
3. Let Android Studio sync the Gradle project and download the required SDK components, toolchain, and dependencies. Configure the local SDK path through Android Studio if needed.
4. Run the `app` configuration on your emulator or device. Grant camera permission to use the scanner preview.

To build a debug APK from a terminal on macOS or Linux:

```bash
./gradlew assembleDebug
```

On Windows, use `gradlew.bat assembleDebug`. The debug APK is generated under `app/build/outputs/apk/debug/`.

## Project layout

```text
app/src/main/java/ai/vitalia/android/
├── MainActivity.kt       # App entry point and screen navigation
└── ui/
    ├── auth/             # Welcome, sign-in, and sign-up
    ├── onboarding/       # Profile and health information
    ├── home/             # Home UI and shared product components
    ├── search/           # Search results
    ├── details/          # Product information
    ├── profile/          # Profile and appearance preference
    ├── scanner/          # Camera and gallery preview
    └── theme/            # Compose theme and color definitions
```

The UI designs are maintained in Stitch. See [AGENTS.md](AGENTS.md) for the design source and project conventions.

## Next steps

1. Connect barcode recognition and product lookup to the scanner.
2. Integrate authentication, profile storage, and backend services.
3. Replace sample product data with real product and nutrition information.
4. Build personalized scoring and ingredient explanations around each user's profile.
5. Review the app on representative devices, including accessibility, permissions, and both appearance modes.
