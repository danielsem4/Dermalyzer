# Dermalyzer: Personal Beauty & Skincare Advisor

Kotlin Multiplatform app that scans cosmetic product labels via camera OCR, analyzes ingredients using a hybrid local database + AI engine, and presents results in plain language.

## Architecture

Clean Architecture with MVVM/MVI. Modular structure following the promsMultiplatform pattern with convention plugins.

### Module Groups

| Group | Purpose |
|-------|---------|
| `core/` | Shared foundation: domain (Result, DataError, interfaces), data (networking, auth), presentation (UiText, base utils), designsystem (theme, shared components) |
| `feature/` | Feature modules, each with 3 layers: domain → data → presentation |
| `composeApp/` | App entry point, root navigation, DI initialization |
| `server/` | Ktor backend for AI-powered ingredient analysis |
| `iosApp/` | Native iOS entry point (SwiftUI wrapper for ComposeApp framework) |
| `shared/` | Legacy KMP shared code (being migrated to core/ modules) |

### Convention Plugins (build-logic/convention/)

| Plugin | ID | Use For |
|--------|----|---------|
| KMP Library | `convention.kmp.library` | Domain layers — Android + iOS targets, serialization, auto-namespace |
| CMP Library | `convention.cmp.library` | UI modules without DI — extends KMP + Compose, Material 3 |
| CMP Feature | `convention.cmp.feature` | Feature presentation/data — extends CMP Library + Koin, Lifecycle, Navigation, auto-depends on core:presentation + core:designsystem |
| CMP Application | `convention.cmp.application` | composeApp entry point — Android app + KMP + Compose + iOS framework |

### Three-Layer Feature Pattern

```
feature/<name>/
  domain/       → convention.kmp.library   (interfaces, models, use cases — pure Kotlin)
  data/         → convention.cmp.feature   (Ktor services, DTOs, mappers, Koin module)
  presentation/ → convention.cmp.feature   (ViewModels, Compose screens, navigation, Koin module)
```

### Dependency Rules

- domain → core:domain only
- data → core:domain, core:data, own domain
- presentation → core:domain, core:presentation, core:designsystem, own domain + data
- Never: feature → feature (use navigation or core interfaces)

## Code Conventions

- **Package**: `org.dermalyzer` (auto-derived from Gradle path by convention plugins)
- **Style**: `kotlin.code.style=official`
- **JVM target**: 17
- **DI**: Koin 4.1.0
- **Error handling**: `Result<D, E>` sealed interface + `DataError` (core:domain)
- **UI text**: `UiText` sealed interface (core:presentation)
- **Navigation**: Type-safe serializable routes per feature
- **ViewModel pattern**: State (data class) + Action (sealed) + Event (sealed)
- **Dependencies**: Version catalog `gradle/libs.versions.toml`, convention plugins handle common deps

## Build Commands

```bash
# Android
./gradlew :composeApp:assembleDebug

# Server
./gradlew :server:run

# iOS
# Open iosApp/ in Xcode

# Tests
./gradlew check                              # All tests
./gradlew :core:domain:allTests              # Core domain
./gradlew :feature:<name>:<layer>:allTests   # Feature module
./gradlew :server:test                       # Server
```

## Key Versions

| Dependency | Version |
|------------|---------|
| Kotlin | 2.3.20 |
| Compose Multiplatform | 1.10.3 |
| Ktor | 3.4.1 |
| Koin | 4.1.0 |
| Material 3 | 1.10.0-alpha05 |
| kotlinx-serialization | 1.9.0 |

## Key Decisions

- **Modular architecture**: Convention plugins for DRY build config (matching promsMultiplatform)
- **Hybrid analysis**: Local ingredient DB + AI fallback via server
- **OCR-first input**: Camera label scanning is primary data entry
- **Offline-first**: App works with local DB alone; AI is enhancement

## Further Reading

- `docs/architecture.md` — Data flow, analysis engine, module responsibilities
- `.claude/skills/` — Development workflow skills
