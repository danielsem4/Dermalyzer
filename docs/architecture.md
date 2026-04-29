# Dermalyzer Architecture

## Overview

Dermalyzer is a Kotlin Multiplatform application that serves as a personal beauty and skincare advisor. It follows Clean Architecture with MVVM/MVI, using a modular structure with convention plugins (matching the promsMultiplatform architecture). Business logic is isolated in domain layers, platform-specific capabilities use expect/actual, and Koin provides dependency injection.

## Data Flow

```
Camera --> OCR Engine --> Ingredient Tokenizer --> DB Lookup --> [AI Fallback] --> Results Aggregator --> UI
   |            |                |                    |               |                  |              |
 raw        raw text       List<String>          List<Ingredient>  List<Ingredient>   ScanResult     Compose
 frames    (label)         (INCI names)          (from local DB)   (from AI)          (merged)       screens
```

- **Camera --> OCR Engine**: Platform camera APIs (CameraX on Android, Vision on iOS) capture and process frames.
- **OCR Engine --> Tokenizer**: OCR produces raw text; tokenizer parses INCI format into individual ingredient names.
- **Tokenizer --> DB Lookup**: Local database lookup returns known `Ingredient` objects with safety ratings.
- **DB Lookup --> AI Fallback**: Unrecognized ingredients are batched and sent to the Ktor server.
- **AI Fallback --> Aggregator**: Server returns AI-analyzed ingredients; all results are merged into a `ScanResult`.
- **Aggregator --> UI**: Results rendered as Material 3 Compose screens with safety badges and recommendations.

## Analysis Engine

4-step hybrid approach:

1. **Tokenization** — Parse INCI-formatted text: comma separation, parenthetical aliases, concentration handling
2. **Local DB Lookup** — Query local database per ingredient. Returns `Result<Ingredient, DataError.Local>`
3. **AI Fallback** — Unknown ingredients sent to server → AI provider. Server proxies all AI calls (client never contacts AI directly)
4. **Aggregation** — Merge results, compute overall safety score, attach alternatives

## Module Architecture

### Convention Plugins (build-logic/convention/)

Convention plugins eliminate build file boilerplate and enforce consistency:

| Plugin | Extends | Configures |
|--------|---------|-----------|
| `convention.kmp.library` | — | Android + iOS targets, serialization, namespace from Gradle path, resource prefix, compiler options (-Xexpect-actual-classes) |
| `convention.cmp.library` | kmp.library | + Compose compiler, UI, Foundation, Material 3, Material Icons |
| `convention.cmp.feature` | cmp.library | + Koin DI, Lifecycle, Navigation, auto-depends on core:presentation + core:designsystem |
| `convention.cmp.application` | — | Android app + KMP + Compose + iOS framework |

Helper utilities in `org.dermalyzer.convention`:
- `PathUtil.kt` — Gradle path → package name, resource prefix, framework name
- `ProjectExt.kt` — Version catalog access (`project.libs`)
- `KotlinMultiplatform.kt` — Configures KMP targets and compiler options
- `KotlinAndroid.kt` — Configures Android SDK, Java 17, desugaring
- `KotlinAndroidTarget.kt` — Configures KMP Android target with JVM 17
- `KotlinIosTargets.kt` — Configures iOS framework targets

### Core Modules

| Module | Plugin | Responsibility |
|--------|--------|---------------|
| `core:domain` | kmp.library | `Result<D,E>` sealed interface, `DataError`, shared interfaces (auth, services), domain DTOs |
| `core:data` | cmp.feature | `HttpClientFactory`, typed HTTP extensions (`get<T>`, `post<Req,Res>`), platform error handling (expect/actual), DataStore |
| `core:presentation` | cmp.library | `UiText` sealed interface (DynamicString, StringResource), `DataError` → `UiText` conversion, base ViewModel utilities |
| `core:designsystem` | cmp.library | `DermalyzerTheme`, Material 3 colors/typography, shared components (SafetyBadge, IngredientCard) |

### Feature Modules (Three-Layer Pattern)

Each feature has three sub-modules:

```
feature/<name>/
  domain/       → convention.kmp.library
  data/         → convention.cmp.feature
  presentation/ → convention.cmp.feature
```

**Domain**: Interfaces, models, use cases. Pure Kotlin, depends only on `core:domain`.

**Data**: Ktor service implementations, DTOs, mappers. Depends on `core:domain`, `core:data`, own domain. Provides Koin module.

**Presentation**: ViewModels (MVVM/MVI), Compose screens, navigation routes. Depends on `core:domain`, `core:presentation`, `core:designsystem`, own domain + data. Provides Koin module.

### Application Module

`composeApp/` is the entry point:
- Root navigation (`NavigationRoot.kt`) composes all feature graphs
- DI initialization (`initKoin.kt`) aggregates all Koin modules
- Platform entry points: `MainActivity.kt` (Android), `MainViewController.kt` (iOS)

### Server Module

`server/` is a pure JVM Ktor application:
- Proxies AI analysis requests (client never calls AI directly)
- API key management via environment variables
- Response caching and rate limiting
- Currently: `embeddedServer(Netty)` with basic routing

## Key Patterns

### Error Handling (Result Type)

```kotlin
sealed interface Result<out D, out E: Error> {
    data class Success<out D>(val data: D) : Result<D, Nothing>
    data class Failure<out E: Error>(val error: E) : Result<Nothing, E>
}

sealed interface DataError : Error {
    enum class Remote : DataError { BAD_REQUEST, UNAUTHORIZED, NO_INTERNET, SERVER_ERROR, ... }
    enum class Local : DataError { DISK_FULL, NOT_FOUND, UNKNOWN }
}
```

### MVVM/MVI (Presentation)

```kotlin
State  → data class (immutable, observed via StateFlow)
Action → sealed interface (user input, handled by ViewModel)
Event  → sealed interface (one-time effects: navigation, toasts)
```

### DI (Koin)

Each module provides a Koin module. All aggregated in `composeApp/.../di/initKoin.kt`.

### Navigation (Type-Safe)

```kotlin
@Serializable data object ScanGraph
@Serializable data object Scanner
@Serializable data class Results(val scanId: Long)
```

## Technology Choices

| Concern | Technology | Version |
|---------|-----------|---------|
| Language | Kotlin (Multiplatform) | 2.3.20 |
| Build | Gradle + Convention Plugins | AGP 8.11.2 |
| UI | Compose Multiplatform + Material 3 | 1.10.3 / 1.10.0-alpha05 |
| DI | Koin | 4.1.0 |
| Networking | Ktor (client + server) | 3.4.1 |
| Serialization | kotlinx-serialization | 1.9.0 |
| OCR (Android) | CameraX + ML Kit | Planned |
| OCR (iOS) | Apple Vision framework | Planned |
| Local DB | Room (KMP) | Planned |
| AI Analysis | Server-side, provider TBD | Planned |

## Dependency Rules

```
core:domain         ← no project dependencies
core:data           ← core:domain
core:presentation   ← core:domain
core:designsystem   ← (standalone)

feature:X:domain       ← core:domain
feature:X:data         ← core:domain, core:data, feature:X:domain
feature:X:presentation ← core:domain, core:presentation, core:designsystem, feature:X:domain, feature:X:data

composeApp ← all feature presentation modules, core modules
server     ← shared (legacy), standalone Ktor
```
