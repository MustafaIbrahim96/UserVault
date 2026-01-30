# UserVault App

UserVault is a modern Android application built to showcase best practices in native Android development using Kotlin and Jetpack Compose. The app provides a simple interface for users to input and view personal data, while demonstrating a robust, scalable, and maintainable architecture.

## ✨ Features

-   **Input Screen**: A clean and intuitive form where users can enter their name, age, job title, and gender.
-   **Display Screen**: A list that dynamically displays all user data stored in the local database.
-   **Settings Screen**: Allows users to switch between **light** and **dark** themes and change the application language (supports English and Arabic).
-   **Clean Architecture**: The project follows Clean Architecture principles, separating logic into Presentation (UI), Domain (Use Cases), and Data (Repository and Data Sources) layers.
-   **MVVM Pattern**: The UI layer is built using the Model-View-ViewModel (MVVM) pattern for a clear separation of concerns.
-   **Custom Design System**: Includes a custom design system with support for both light and dark themes.
-   **Localization**: Supports multiple languages to provide a localized user experience.
-   **Unit Testing**: Comprehensive unit tests are included to ensure the business logic is reliable and bug-free.
-   **Dependency Injection**: Uses Hilt for efficient dependency injection throughout the app.

## 📸 Screenshots

| Light Theme |                        Dark Theme                        |
| :---: |:--------------------------------------------------------:|
| **Input Screen** |                     **Input Screen**                     |
| ![Input Screen Light](screenshots/input_light.jpeg) |    ![Input Screen Dark](screenshots/input_dark.jpeg)     |
| **Display Screen** |                    **Display Screen**                    |
| ![Display Screen Light](screenshots/display_light.jpeg) |  ![Display Screen Dark](screenshots/display_dark.jpeg)   |
| **Settings Screen** |                   **Settings Screen**                    |
| ![Settings Screen Light](screenshots/settings_light.jpeg) | ![Settings Screen Dark](screenshots/settings_dark.jpeg)  |
| **Empty State** |                     **Empty State**                      |
| ![Empty State Light](screenshots/empty_display_light.jpeg) | ![Empty State Dark](screenshots/empty_display_dark.jpeg) |

## 🛠 Technical Stack

-   **Framework**: Android Native
-   **Programming Language**: Kotlin
-   **UI Toolkit**: Jetpack Compose
-   **Architecture**: Clean Architecture, MVVM
-   **Dependency Injection**: Hilt
-   **Database**: Room
-   **Asynchronous Programming**: Kotlin Coroutines & Flow
-   **Navigation**: Navigation Compose
-   **Preferences**: DataStore for theme and language settings

## 🚀 Getting Started

To get the project up and running, follow these steps:

1.  **Clone the repository:**
    ```bash
    git clone https://github.com/MustafaIbrahim96/UserVault.git
    ```
2.  **Open in Android Studio:**
    Open the project in Android Studio (Iguana or newer is recommended).
3.  **Sync and Build:**
    Allow Gradle to sync the project, then build and run the `app` module on an emulator or a physical device.
