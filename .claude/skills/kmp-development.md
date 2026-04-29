---
name: kmp-development
description: Use when writing Kotlin Multiplatform code — convention plugins, module structure, expect/actual, Compose patterns, Gradle conventions
type: instruction
---

# KMP Development Patterns

Reference: See `CLAUDE.md` for module overview, `docs/architecture.md` for data flow.

## Convention Plugins (build-logic)

All module configuration is managed through convention plugins in `build-logic/convention/`. Never configure targets, SDK versions, or common dependencies directly in a module's `build.gradle.kts`.

| Plugin ID | Use For | What It Configures |
|-----------|---------|-------------------|
| `convention.kmp.library` | Pure KMP modules (domain layers) | Android + iOS targets, serialization, namespace from path, resource prefix, compiler options |
| `convention.cmp.library` | Compose UI modules (core:presentation, core:designsystem) | Extends kmp.library + Compose compiler, UI, Foundation, Material 3, Material Icons |
| `convention.cmp.feature` | Feature presentation/data modules | Extends cmp.library + Koin DI, Lifecycle, Navigation, auto-depends on core:presentation + core:designsystem |
| `convention.cmp.application` | composeApp entry point | Android app + KMP + Compose + iOS framework |

### Module build.gradle.kts should be minimal:
```kotlin
// core:domain — pure KMP
plugins { alias(libs.plugins.convention.kmp.library) }

// core:data — needs Compose + DI
plugins { alias(libs.plugins.convention.cmp.feature) }
kotlin { sourceSets { commonMain.dependencies { implementation(projects.core.domain) } } }

// feature:scan:presentation
plugins { alias(libs.plugins.convention.cmp.feature) }
kotlin { sourceSets { commonMain.dependencies {
    implementation(projects.core.domain)
    implementation(projects.feature.scan.domain)
} } }
```

## Module Organization

### Three-Layer Pattern (per feature)

```
feature/<name>/
  domain/      → convention.kmp.library    (interfaces, models, use cases — pure Kotlin)
  data/        → convention.cmp.feature    (implementations, DTOs, mappers, Ktor services)
  presentation/→ convention.cmp.feature    (ViewModels, Compose UI, navigation routes)
```

### Core Modules

```
core/
  domain/      → convention.kmp.library    (Result, DataError, shared interfaces)
  data/        → convention.cmp.feature    (HttpClientFactory, platform networking, auth)
  presentation/→ convention.cmp.library    (UiText, base ViewModels, shared UI utils)
  designsystem/→ convention.cmp.library    (Theme, colors, typography, shared components)
```

### Dependency Rules

- **domain** depends on: `core:domain` only (no Compose, no platform, no DI)
- **data** depends on: `core:domain`, `core:data`, its own `domain`
- **presentation** depends on: `core:domain`, `core:presentation`, `core:designsystem`, its own `domain` + `data`
- **Never**: feature → feature dependency. Communicate via navigation or shared core interfaces.

## Package Naming (Auto-Derived)

Convention plugins auto-derive package names from the Gradle path via `PathUtil.kt`:

| Gradle Path | Package Name |
|-------------|-------------|
| `:core:domain` | `org.dermalyzer.core.domain` |
| `:core:data` | `org.dermalyzer.core.data` |
| `:feature:scan:presentation` | `org.dermalyzer.feature.scan.presentation` |

**Do not hardcode namespaces** — the convention plugin handles it.

## Source Set Decision Tree

- Uses Android SDK APIs? → `androidMain`
- Uses iOS/Darwin APIs? → `iosMain`
- Everything else → `commonMain` (default)

## expect/actual Pattern

```
shared pattern:
  commonMain/  → expect fun/class declaration
  androidMain/ → actual implementation
  iosMain/     → actual implementation
```

Use for: platform-specific networking error handling, database drivers, camera/OCR, sensor access.

## Gradle Conventions

### Adding a dependency
1. Add version to `[versions]` in `gradle/libs.versions.toml`
2. Add library to `[libraries]` section
3. Reference as `libs.<library.alias>` in the module's `build.gradle.kts`

### Adding a new feature module
1. Create `feature/<name>/domain/`, `feature/<name>/data/`, `feature/<name>/presentation/`
2. Add `build.gradle.kts` to each with the appropriate convention plugin
3. Add `include(":feature:<name>:domain")` etc. to `settings.gradle.kts`
4. Create source directories: `src/commonMain/kotlin/org/dermalyzer/feature/<name>/<layer>/`

## Key Technical Details

- JVM target: 17 (set by convention plugins)
- Android: minSdk 24, targetSdk 36, compileSdk 36
- iOS targets: `iosX64`, `iosArm64`, `iosSimulatorArm64`
- Kotlin: 2.3.20, Compose Multiplatform: 1.10.3
- DI: Koin 4.1.0
- Serialization: kotlinx.serialization 1.9.0
