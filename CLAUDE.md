# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

YetAnotherCalc is an Android calculator application built with Kotlin and Jetpack Compose. The project uses modern Android development practices with Material Design 3 and targets Android API 31+ (Android 12).

**Package**: `com.disah.yetanothercalc`
**Min SDK**: 31 (Android 12)
**Target SDK**: 36
**Compile SDK**: 36

## Build Commands

### Building the Project
```bash
# Build debug APK
./gradlew assembleDebug

# Build release APK (unsigned)
./gradlew assembleRelease

# Install and run on connected device/emulator
./gradlew installDebug

# Clean build
./gradlew clean
```

### Running Tests
```bash
# Run all unit tests
./gradlew test

# Run unit tests for debug variant
./gradlew testDebugUnitTest

# Run instrumented tests (requires connected device/emulator)
./gradlew connectedAndroidTest

# Run specific test class
./gradlew test --tests com.disah.yetanothercalc.ExampleUnitTest

# Run specific instrumented test
./gradlew connectedAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.disah.yetanothercalc.ExampleInstrumentedTest
```

### Code Quality
```bash
# Lint check
./gradlew lint

# Generate lint report
./gradlew lintDebug
```

### Dependency Management
```bash
# Show dependency tree
./gradlew :app:dependencies

# Check for dependency updates
./gradlew dependencyUpdates
```

## Architecture

### Project Structure
- **Single Activity Architecture**: Uses `MainActivity` as the sole activity with Jetpack Compose for UI
- **MVVM + Clean Architecture**: Separated into domain, presentation, and UI layers
  - **Domain Layer**: Pure business logic (CalculatorEngine, models) - no Android dependencies
  - **Presentation Layer**: ViewModel with StateFlow for reactive state management
  - **UI Layer**: Composable functions for declarative UI
- **Compose-first UI**: All UI components are built with Jetpack Compose, no XML layouts
- **Material 3**: Uses Material Design 3 with dynamic color support (Android 12+)
- **Responsive Design**: Adapts to portrait/landscape orientation with scroll support

### Technology Stack
- **Language**: Kotlin 2.0.21
- **UI Framework**: Jetpack Compose (BOM 2024.09.00)
- **Build System**: Gradle with Kotlin DSL (.kts files)
- **Dependency Management**: Version catalog (`gradle/libs.versions.toml`)
- **Testing**: JUnit 4 for unit tests, Espresso for instrumented tests

### Key Files
- `app/build.gradle.kts`: App-level Gradle configuration with dependencies
- `build.gradle.kts`: Root-level build configuration with plugin versions
- `gradle/libs.versions.toml`: Centralized version catalog for all dependencies
- `app/src/main/java/com/disah/yetanothercalc/MainActivity.kt`: Main entry point
- `app/src/main/java/com/disah/yetanothercalc/domain/`: Business logic layer (CalculatorEngine, models)
- `app/src/main/java/com/disah/yetanothercalc/presentation/`: UI layer (ViewModel, Composables)
- `app/src/main/java/com/disah/yetanothercalc/ui/theme/`: Theme configuration (Color, Type, Theme)

### Theme System
The app uses Material 3 theming with:
- **Dynamic color support**: Adapts to system colors on Android 12+
- **Dark/Light modes**: Follows system theme preference
- **Theme composable**: `YetAnotherCalcTheme` wraps all UI content
- Theme colors defined in `ui/theme/Color.kt`
- Typography defined in `ui/theme/Type.kt`

### Gradle Configuration
- **Java Version**: Java 11 (source and target compatibility)
- **Version Catalog**: All dependencies managed via `libs.versions.toml`
- **ProGuard**: Disabled for release builds (can be enabled in `app/build.gradle.kts`)
- **Compose Compiler Plugin**: Uses Kotlin Compose compiler plugin

## Development Workflow

### Adding New Compose Screens
1. Create new Composable functions in appropriate package under `app/src/main/java/com/disah/yetanothercalc/`
2. Use `@Preview` annotation for preview support in Android Studio
3. Wrap UI in `YetAnotherCalcTheme` for consistent theming
4. Follow Material 3 design patterns

### Adding Dependencies
1. Add version to `[versions]` section in `gradle/libs.versions.toml`
2. Add library definition to `[libraries]` section
3. Reference in `app/build.gradle.kts` using `implementation(libs.library.name)`

### Testing Compose UI
- Use `@Preview` for quick visual verification
- Write UI tests using Compose Testing framework (`androidx.compose.ui.test.junit4`)
- Instrumented tests go in `app/src/androidTest/`
- Unit tests go in `app/src/test/`

## Important Notes

### Compose Best Practices
- Always use `Modifier` parameters in Composables for flexibility
- Prefer state hoisting for reusable components
- Use `remember` and `rememberSaveable` appropriately for state management
- Follow unidirectional data flow pattern

### Build Configuration
- Edge-to-edge display is enabled by default (`enableEdgeToEdge()`)
- Uses Scaffold for consistent layout structure
- Minimum SDK 31 means some newer Android APIs are available without compatibility checks