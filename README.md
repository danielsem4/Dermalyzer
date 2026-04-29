# Dermalyzer

**Personal Beauty & Skincare Advisor**

Dermalyzer helps you understand what is actually in your cosmetic and skincare products. Scan a product label with your camera and get clear, plain-language explanations of every ingredient listed.

---

## What It Does

Cosmetic product labels are notoriously difficult to read. Ingredients are listed using scientific and chemical names that mean nothing to most consumers.

Dermalyzer solves this by letting you scan a product label and instantly receive:

- **Plain-language explanations** of what each ingredient is and what it does
- **Safety ratings** indicating whether an ingredient is widely considered safe or flagged for concern
- **Specific concerns** such as allergens, comedogenic ingredients, or controversial additives
- **Better alternatives** when a questionable ingredient is detected

The app uses a hybrid approach: a local ingredient database for fast offline lookups combined with an AI analysis engine for ingredients not yet catalogued.

---

## Tech Stack

| Technology | Version |
|---|---|
| Kotlin | 2.3.20 |
| Compose Multiplatform | 1.10.3 |
| Ktor | 3.4.1 |
| Koin | 4.1.0 |
| Material 3 | 1.10.0-alpha05 |
| kotlinx-serialization | 1.9.0 |
| CameraX / ML Kit (Android) | Planned |
| Apple Vision Framework (iOS) | Planned |

---

## Prerequisites

- **JDK 17** or higher
- **Android SDK** with compileSdk 36 (minSdk 24, targetSdk 36)
- **Xcode** (latest stable) for building and running the iOS target
- **Gradle wrapper** is included — no separate Gradle installation required

---

## Quick Start

### Android

```shell
./gradlew :composeApp:assembleDebug
```

### Server

```shell
./gradlew :server:run
```

### iOS

Open the `iosApp/` directory in Xcode and run.

---

## Project Structure

```
Dermalyzer/
  build-logic/       -- Convention plugins for DRY build configuration
    convention/      -- Plugin implementations (KMP Library, CMP Library, CMP Feature, CMP Application)
  core/              -- Shared foundation modules
    domain/          -- Result type, DataError, shared interfaces (pure Kotlin)
    data/            -- Networking (HttpClient), platform error handling
    presentation/    -- UiText, base ViewModel utilities
    designsystem/    -- Material 3 theme, colors, typography, shared components
  feature/           -- Feature modules (three-layer: domain/data/presentation each)
  composeApp/        -- App entry point, root navigation, DI initialization
  server/            -- Ktor backend API for AI-powered analysis
  iosApp/            -- Native iOS app entry point (SwiftUI shell)
  shared/            -- Legacy KMP shared code
```

Each feature module follows the **three-layer pattern**:
- **domain/** — Interfaces, models, use cases (pure Kotlin, no framework dependencies)
- **data/** — Service implementations, DTOs, mappers, Koin DI module
- **presentation/** — ViewModels, Compose screens, navigation routes, Koin DI module

---

## Architecture

Clean Architecture with MVVM/MVI, powered by convention plugins that eliminate build file boilerplate. See `docs/architecture.md` for the full data flow and module responsibility breakdown.

---

## Planned Features

- Camera-based OCR scanning of cosmetic product ingredient labels
- Local ingredient database with safety ratings, categories, and descriptions
- AI-powered analysis for ingredients not found in the local database
- Scan history for reviewing past products
- Side-by-side product comparison
- Personalized recommendations based on skin type and sensitivities

---

## Contributing

Contributions are welcome. When submitting a pull request:

- Follow standard [Kotlin coding conventions](https://kotlinlang.org/docs/coding-conventions.html)
- Follow the three-layer feature module pattern
- Use convention plugins — do not hardcode build configuration
- Write tests for business logic in domain modules
- Keep pull requests focused on a single concern

---

## License

License information to be determined.
