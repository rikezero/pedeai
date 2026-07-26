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

## Design decisions

- **Order number is not shown while creating an order.** It is a Room `autoGenerate` primary key, assigned only after the row is inserted, so it cannot be displayed before the user taps Save. It does appear afterwards, in the orders list.
- **Products are free text, not a catalog.** Nothing in the spec or the provided wireframes asks for a predefined product list; each item description is typed by the user at order time, like a line on a standalone invoice.
- **No remote API.** The spec provided wireframes only, no backend contract. `OrderRepository` is an interface so a network-backed implementation could replace the current Room-only one later without touching the ViewModels or screens.
