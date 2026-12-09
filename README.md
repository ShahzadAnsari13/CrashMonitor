# CrashMonitor

CrashMonitor is a native Android application designed to demonstrate fatal and non-fatal exception handling using Firebase Crashlytics.

The application intentionally generates NullPointerExceptions to demonstrate crash reporting, exception handling, contextual logging, and debugging through the Firebase Crashlytics dashboard.
## Download APK

[Download CrashMonitor v1.0.0](https://github.com/ShahzadAnsari13/CrashMonitor/releases/tag/v1.0.0)

- Build Type: Debug APK
- Minimum Android Version: Android 7.0 (API 24)
- Tested on: Physical Android 14 device
- 
## Features

- Intentional fatal crash generation
- Non-fatal exception handling and reporting
- Firebase Crashlytics integration
- Custom debugging keys and contextual logs
- Exception trigger timestamp tracking
- Non-fatal exception confirmation without application termination
- Material Design interface

## Application Screenshots

<p align="center">
  <img src="screenshots/08_app_ui.png" width="280" alt="Application Home Screen"/>
  <img src="screenshots/09_non_fatal_success.png" width="280" alt="Non-Fatal Exception Confirmation"/>
</p>

## Technology Stack

| Technology | Purpose |
|---|---|
| Kotlin | Android application development |
| Android SDK | Native Android development |
| XML | User interface |
| Material Components | UI design |
| View Binding | Type-safe view access |
| Firebase Crashlytics | Crash and exception reporting |
| Firebase Analytics | Analytics and crash breadcrumbs |
| Gradle Kotlin DSL | Build configuration |
| Git & GitHub | Version control |

## Application Configuration

- Application Name: CrashMonitor
- Package Name: `com.shahzad.crashmonitor`
- Minimum SDK: 24 (Android 7.0)
- Target SDK: 36
- Version: 1.0

## Crash Reporting Implementation

### 1. Fatal Crash

The application intentionally throws an uncaught NullPointerException when the user selects the **Generate Fatal Crash** button.

```kotlin
throw NullPointerException(
    "Intentional fatal crash for Crashlytics testing"
)
```

Expected behavior:

- The application terminates.
- Firebase Crashlytics captures the fatal exception.
- The crash report is uploaded after the application is relaunched, subject to network availability.

### 2. Non-Fatal Exception

The application intentionally generates a NullPointerException inside a try-catch block and explicitly reports it to Firebase Crashlytics.

```kotlin
try {
    throw NullPointerException(
        "Intentional non-fatal exception for Crashlytics testing"
    )
} catch (exception: NullPointerException) {
    crashlytics.recordException(exception)
}
```

Expected behavior:

- The exception is caught and reported.
- The application continues running.
- A confirmation message displays the exception trigger timestamp.

## Contextual Debugging Information

The following custom keys are attached to crash reports:

| Custom Key | Description |
|---|---|
| `app_name` | Application name |
| `screen_name` | Screen where the exception occurred |
| `crash_type` | Fatal or non-fatal classification |
| `trigger_action` | User action that triggered the exception |
| `exception_type` | Type of exception |
| `trigger_timestamp` | Date and time of the exception trigger |

Custom logs are also recorded to provide additional debugging context.

## Firebase Crashlytics Verification

Both fatal and non-fatal NullPointerExceptions were successfully verified in the Firebase Crashlytics dashboard using a physical Android 14 device.

### Crashlytics Dashboard

![Crashlytics Dashboard](screenshots/01_crashlytics_dashboard.png)

### Fatal Crash Evidence

| Evidence | Screenshot |
|---|---|
| Exception and stack trace | [View Screenshot](screenshots/02_fatal_stacktrace.png) |
| Custom debugging keys | [View Screenshot](screenshots/03_fatal_custom_keys.png) |
| Crashlytics logs | [View Screenshot](screenshots/04_fatal_logs.png) |

### Non-Fatal Exception Evidence

| Evidence | Screenshot |
|---|---|
| Exception and stack trace | [View Screenshot](screenshots/05_non_fatal_stacktrace.png) |
| Custom debugging keys | [View Screenshot](screenshots/06_non_fatal_custom_keys.png) |
| Crashlytics logs | [View Screenshot](screenshots/07_non_fatal_logs.png) |

## Project Structure

```text
CrashMonitor/
├── app/
│   ├── src/main/
│   │   ├── java/com/shahzad/crashmonitor/
│   │   │   └── MainActivity.kt
│   │   ├── res/
│   │   │   ├── drawable/
│   │   │   ├── layout/
│   │   │   └── values/
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts
├── screenshots/
├── build.gradle.kts
├── settings.gradle.kts
├── gradlew
├── gradlew.bat
└── README.md
```

## Setup and Installation

### Prerequisites

- Android Studio
- JDK 17 or a compatible Android Studio bundled JDK
- Android SDK compatible with the project configuration
- Firebase account
- Android device or emulator running API 24 or above

### Step 1: Clone the Repository

```bash
git clone https://github.com/ShahzadAnsari13/CrashMonitor.git
cd CrashMonitor
```

### Step 2: Configure Firebase

1. Open the [Firebase Console](https://console.firebase.google.com/).
2. Create a Firebase project.
3. Register an Android application using the package name:

   `com.shahzad.crashmonitor`

4. Download the `google-services.json` configuration file.
5. Place the file inside the `app/` directory.
6. Enable Firebase Crashlytics.
7. Open the project in Android Studio and sync Gradle.

The `google-services.json` file is intentionally excluded from version control. Developers must provide their own Firebase configuration to build the project.

### Step 3: Build the Application

On Windows:

```powershell
.\gradlew.bat :app:assembleDebug
```

On macOS or Linux:

```bash
./gradlew :app:assembleDebug
```

The generated debug APK will be available at:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Testing Instructions

### Test Fatal Crash

1. Install and launch the application.
2. Tap **Generate Fatal Crash**.
3. Observe that the application terminates.
4. Relaunch the application.
5. Open Firebase Console and navigate to Crashlytics.
6. Verify the fatal NullPointerException, stack trace, custom keys, and timestamp.

### Test Non-Fatal Exception

1. Launch the application.
2. Tap **Generate Non-Fatal Exception**.
3. Verify that the application remains operational.
4. Observe the confirmation message.
5. Open the Firebase Crashlytics dashboard.
6. Enable the Non-fatals event filter if necessary.
7. Verify the reported exception, stack trace, custom keys, and timestamp.

## Assumptions and Limitations

- This application is intended for crash reporting demonstration and testing purposes.
- Fatal crashes are generated intentionally.
- Crash report delivery depends on network availability and Firebase processing.
- Non-fatal confirmation indicates that the exception has been recorded locally, not that Firebase has confirmed server-side delivery.
- Fatal crash reports may require an application relaunch before uploading.
- Dashboard visibility depends on the selected event filters and date range.
- The application has been manually tested on a physical Android 14 device.

## Developer

**Shahzad Ansari**

Android Developer | Kotlin

[GitHub Profile](https://github.com/ShahzadAnsari13)

---

Developed as an Android technical assessment to demonstrate Firebase Crashlytics integration, exception handling, and contextual crash reporting.
