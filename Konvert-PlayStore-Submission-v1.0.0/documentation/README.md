# Konvert — Unit Converter

A fast, offline unit converter for Android built with Kotlin and Jetpack Compose.

## Features

- **8 categories**: Length, Weight, Temperature, Volume, Speed, Area, Time, Data
- **50+ units** with accurate conversion formulas
- **Favorites**: Save frequently used conversions
- **Offline-first**: No internet required
- **Private**: No data collection, no analytics, no ads
- **Material 3**: Dynamic colors, light/dark themes

## Tech Stack

- Kotlin 2.0
- Jetpack Compose + Material 3
- MVVM + Clean Architecture
- Hilt for dependency injection
- DataStore Preferences for local persistence
- Coroutines + Flow for reactive state

## Project Structure

```
app/src/main/java/com/konvert/app/
├── ui/
│   ├── screens/         # Composable screens
│   ├── components/      # Reusable UI components
│   ├── viewmodels/      # ViewModels (MVVM)
│   ├── theme/           # Colors, typography, theme
│   └── navigation/      # Nav graph + routes
├── domain/
│   ├── models/          # Data models + unit registry
│   └── usecases/        # Business logic
├── data/
│   ├── local/           # DataStore preferences
│   └── repository/      # Repository layer
├── di/                  # Hilt modules
├── utils/               # Formatting utilities
├── MainActivity.kt
└── KonvertApplication.kt
```

## Requirements

- Android Studio Hedgehog (2023.1.1) or later
- JDK 17
- Android SDK 34
- Min SDK 26

## Build

See `BUILD-INSTRUCTIONS.md` for detailed build steps.
