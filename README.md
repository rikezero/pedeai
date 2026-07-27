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

Instrumented UI tests (require an emulator or device):

```
./gradlew connectedDebugAndroidTest
```

## Coverage

```
./gradlew jacocoTestReport
```

The HTML report lands in `app/build/reports/jacoco/jacocoTestReport/html/index.html`.
Android entry points (Activity/Application), generated code, Room declarations, Koin
wiring, DataStore preferences and the Compose UI layer are excluded — those are covered
by the instrumented tests instead of by line coverage.

A coverage floor of 80% for both lines and branches is enforced and runs as part of
`./gradlew check`:

```
./gradlew jacocoCoverageVerification
```

Current figures are 97% line and 92% branch coverage across 70 unit tests, so the
threshold leaves deliberate headroom: routine refactors won't break the build, but a
real regression in tested logic will.

## Design decisions

- **Order number is not shown while creating an order.** It is a Room `autoGenerate` primary key, assigned only after the row is inserted, so it cannot be displayed before the user taps Save. It does appear afterwards, in the orders list.
- **Products are free text, not a catalog.** Nothing in the spec or the provided wireframes asks for a predefined product list; each item description is typed by the user at order time, like a line on a standalone invoice.
- **No remote API.** The spec provided wireframes only, no backend contract. `OrderRepository` is an interface so a network-backed implementation could replace the current Room-only one later without touching the ViewModels or screens.
