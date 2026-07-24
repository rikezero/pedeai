# Pedeaí

Android sales order app. Lets users register orders with multiple items (product, quantity, unit price), calculates each item's total and the order's grand total, and keeps a history of all registered orders.

## Stack

- Kotlin
- Jetpack Compose
- Room (local persistence)
- Coroutines
- Koin (dependency injection)
- Clean Architecture (domain / data / presentation) + MVVM

## Requirements

- Android Studio Koala or newer
- JDK 17
- Android SDK 34

## Running the app

Open the project in Android Studio and run `app` on an emulator or device (minSdk 24).

From the command line:

```
./gradlew assembleDebug
```

## Running tests

```
./gradlew testDebugUnitTest
```
