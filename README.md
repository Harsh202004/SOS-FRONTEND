# Smart SOS 🛡️

**Smart SOS** is a modern, AI-ready emergency alert application designed to provide a safety net for users in distress. Whether through a manual trigger or background "Safety Mode" monitoring, the app ensures that help is notified immediately with real-time location data.

## 🚀 Features

-   **Instant SOS Trigger:** A high-visibility, pulse-animated SOS button for manual emergency alerts.
-   **Safety Mode:** A foreground service that monitors for distress signals (AI-ready) while the phone is in your pocket.
-   **Real-time Location Sharing:** Captures precise GPS coordinates and shares them via Google Maps links.
-   **Dual Alert Path:** 
    -   **Primary:** Firebase Firestore for instant cloud-based logging.
    -   **Fallback:** SMS alerts for when the user has a poor data connection.
-   **Contact Management:** Store and manage trusted emergency contacts directly within the app.
-   **Modern UI:** Built entirely with Jetpack Compose and Material 3 for a fluid, intuitive experience.

## 🛠️ Tech Stack

-   **Language:** Kotlin
-   **UI Framework:** Jetpack Compose (Material 3)
-   **Architecture:** MVVM (Model-View-ViewModel)
-   **Backend:** Firebase Firestore
-   **Services:** Google Play Services (Location), Android Foreground Services
-   **State Management:** Kotlin Coroutines & Flow

## 🏁 Getting Started

### Prerequisites

1.  **Android Studio:** Version 2023.3.1 (Iguana) or newer.
2.  **JDK:** Version 17.
3.  **Firebase:** You will need a `google-services.json` file from your Firebase console.

### Setup Instructions

1.  **Clone the Repository:**
    ```bash
    git clone https://github.com/your-username/smart-sos.git
    ```
2.  **Open in Android Studio:**
    Select the root folder and wait for Gradle to index.
3.  **Add Firebase:**
    -   Create a project on the [Firebase Console](https://console.firebase.google.com/).
    -   Add an Android app with the package name `com.smartsos.app`.
    -   Download `google-services.json` and place it in the `app/` directory.
    -   (Optional) Enable Firestore Database in "Test Mode".
4.  **Sync & Run:**
    Click the **Sync Project with Gradle Files** button and run it on an emulator or physical device (Android 8.0+).

## 📱 Permissions

To function correctly, the app requires:
-   **Location:** For capturing your coordinates.
-   **Microphone:** For background distress detection (Safety Mode).
-   **SMS:** To send alerts when offline.
-   **Notifications:** To keep the safety service visible in the background.

## 📝 License

This project is licensed under the MIT License - see the LICENSE file for details.
