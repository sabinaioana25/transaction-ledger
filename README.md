# Android Transaction Ledger

An Android app that displays a list of financial transactions with bulk edit and delete functionality, built with MVI architecture and Jetpack Compose.

## Features

- View a list of transactions with credit/debit indicators
- Loading, error, and success UI states
- Bulk edit mode — select and delete multiple transactions
- MVI architecture (Intent / ScreenState / ViewModel)

## Tech Stack

- **Kotlin**
- **Jetpack Compose** — UI
- **ViewModel + Coroutines** — state management
- **Hilt** — dependency injection
- **JUnit 5 / MockK / Turbine** — testing

## Getting Started

### Prerequisites

- Android Studio Meerkat 2024.3.1 or newer
- JDK 17
- Android SDK with `compileSdk` 36, `minSdk` 26

### Setup

1. Clone the repo
2. Open in Android Studio
3. Let Gradle sync
4. Run on an emulator or device
