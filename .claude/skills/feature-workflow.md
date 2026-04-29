---
name: feature-workflow
description: Use when adding a new end-to-end feature following the three-layer modular architecture
type: instruction
---

# Feature Development Workflow

Use this checklist when building a new feature in the Dermalyzer modular architecture.

## Step 0: Create the Module Structure

```bash
# Create three-layer structure
mkdir -p feature/<name>/domain/src/commonMain/kotlin/org/dermalyzer/feature/<name>/domain
mkdir -p feature/<name>/data/src/commonMain/kotlin/org/dermalyzer/feature/<name>/data
mkdir -p feature/<name>/presentation/src/commonMain/kotlin/org/dermalyzer/feature/<name>/presentation
```

Add to `settings.gradle.kts`:
```kotlin
include(":feature:<name>:domain")
include(":feature:<name>:data")
include(":feature:<name>:presentation")
```

Create `build.gradle.kts` for each:

```kotlin
// domain/build.gradle.kts
plugins { alias(libs.plugins.convention.kmp.library) }
kotlin { sourceSets { commonMain.dependencies { implementation(projects.core.domain) } } }

// data/build.gradle.kts
plugins { alias(libs.plugins.convention.cmp.feature) }
kotlin { sourceSets { commonMain.dependencies {
    implementation(projects.core.domain)
    implementation(projects.core.data)
    implementation(projects.feature.<name>.domain)
} } }

// presentation/build.gradle.kts
plugins { alias(libs.plugins.convention.cmp.feature) }
kotlin { sourceSets { commonMain.dependencies {
    implementation(projects.core.domain)
    implementation(projects.feature.<name>.domain)
    implementation(projects.feature.<name>.data)
} } }
```

## Step 1: Domain Layer

In `feature/<name>/domain/`:
- Define data models (data classes)
- Define service/repository interfaces
- Create use cases (if business logic warrants it)
- **No framework dependencies** — pure Kotlin only

See `.claude/skills/ingredient-domain.md` for domain patterns.

## Step 2: Data Layer

In `feature/<name>/data/`:
- Implement service interfaces (e.g., `KtorXxxService`)
- Define DTOs for API responses
- Write mappers: DTO → domain model
- Create Koin module: `val xxxDataModule = module { singleOf(::KtorXxxService) bind XxxService::class }`

See `.claude/skills/api-integration.md` and `.claude/skills/database-data.md`.

## Step 3: Presentation Layer

In `feature/<name>/presentation/`:
- Create MVVM/MVI components:
  - `XxxState` (data class)
  - `XxxAction` (sealed interface — user input)
  - `XxxEvent` (sealed interface — navigation/side effects)
  - `XxxViewModel` (extends ViewModel)
- Create Compose screens
- Define navigation routes: `@Serializable` route objects
- Create Koin module: `val xxxPresentationModule = module { viewModelOf(::XxxViewModel) }`

See `.claude/skills/ui-design-system.md` for UI patterns.

## Step 4: Wire It Up

1. **DI**: Add data + presentation Koin modules to `initKoin.kt` in `composeApp/`
2. **Navigation**: Add feature graph to `NavigationRoot.kt`
3. **Tests**: Write tests at each layer (see `.claude/skills/testing-patterns.md`)

## Step 5: Verify

```bash
./gradlew :feature:<name>:domain:allTests
./gradlew :feature:<name>:data:allTests
./gradlew :feature:<name>:presentation:allTests
./gradlew :composeApp:assembleDebug
```

## Common Pitfalls

| Pitfall | Prevention |
|---------|-----------|
| Putting platform code in domain | Domain is pure Kotlin — no Android/iOS imports |
| Feature-to-feature dependency | Communicate via navigation or core interfaces |
| Hardcoding namespaces in build.gradle.kts | Convention plugins auto-derive from path |
| Missing Koin module registration | Always add to `initKoin.kt` |
| Skipping the domain layer | Even simple features benefit from interface abstraction |
| Forgetting to add module to settings.gradle.kts | Build will fail — check all 3 includes |

## Feature Sizing Guide

| Size | Layers | Example |
|------|--------|---------|
| Small | domain + presentation | Ingredient detail screen |
| Medium | All 3 layers | Ingredient analysis with API |
| Large | All 3 + expect/actual | Camera OCR scanning |
