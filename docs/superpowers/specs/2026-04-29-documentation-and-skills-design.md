# Dermalyzer: Documentation & Claude Code Skills Design

## Context

Dermalyzer is a **Personal Beauty & Skincare Advisor** — a Kotlin Multiplatform app (Android, iOS, Ktor server) that lets users scan cosmetic product labels via camera (OCR) and get plain-language explanations of ingredients: safety ratings, what each ingredient does, potential concerns, and better alternatives.

The project currently has a KMP scaffold (generated template) with no documentation beyond the default README and no Claude Code skills. This design covers adding **foundation documentation** and **Claude Code skills** to enable efficient, consistent development going forward.

## Deliverables

### Part 1: Documentation (3 files)

#### 1.1 `CLAUDE.md` (project root)

Project conventions file for Claude Code. Contents:

- **Project identity**: "Dermalyzer: Personal Beauty & Skincare Advisor" — scans cosmetic labels via OCR, analyzes ingredients using hybrid local DB + AI approach, presents results in plain language
- **Architecture overview**: Module map with responsibilities
  - `shared/` — Business logic, ingredient models, platform abstractions (`org.dermalyzer`)
  - `composeApp/` — Compose Multiplatform UI (Android + iOS shared UI)
  - `server/` — Ktor backend for AI-powered ingredient analysis
  - `iosApp/` — Native iOS entry point (SwiftUI wrapper for Compose)
- **Code conventions**:
  - Package: `org.dermalyzer`
  - Kotlin style: official Kotlin coding conventions
  - Shared-first philosophy: put code in `commonMain` unless it requires platform APIs
  - Platform-specific code uses `expect`/`actual` pattern
  - Compose UI follows Material 3 patterns
- **Build commands**: Quick reference for `./gradlew` tasks per module
- **Key decisions**: Hybrid analysis (local DB + AI fallback), OCR-first input, KMP shared-first

#### 1.2 `README.md` (rewrite, project root)

Replace the template README:

- App description and purpose (what problem it solves, who it's for)
- Tech stack overview (Kotlin Multiplatform, Compose, Ktor, Material 3)
- Prerequisites (JDK, Android SDK, Xcode for iOS)
- Setup and build instructions for each platform
- Project structure with module explanations
- Planned features overview
- Contributing guidelines (brief)
- License placeholder

#### 1.3 `docs/architecture.md`

Architecture overview document:

- **Data flow diagram** (text-based): Camera → OCR → Ingredient Parser → Analysis Engine → Results UI
- **Analysis engine**: Hybrid approach
  - Step 1: Parse OCR text into individual ingredient names
  - Step 2: Look up each ingredient in local SQLDelight database
  - Step 3: For unknowns or when personalized advice is needed, call AI provider via server
  - Step 4: Aggregate results with safety ratings, descriptions, alternatives
- **Module responsibilities**: What belongs in each Gradle module
- **Technology choices**: OCR library (TBD — CameraX + ML Kit for Android, Vision for iOS), SQLDelight for local DB, Ktor client for API calls, AI provider for analysis fallback
- **Server role**: Proxies AI requests, caches results, hosts shared ingredient database updates

### Part 2: Claude Code Skills (7 files in `.claude/skills/`)

All skills use standard skill frontmatter (`name`, `description`, `type`).

#### 2.1 `kmp-development.md`

**Trigger**: Writing Kotlin Multiplatform code for Dermalyzer

Contents:
- When to use `commonMain` vs platform source sets — decision tree
- `expect`/`actual` pattern: how to declare and implement
- Compose Multiplatform UI patterns: `@Composable` in `commonMain`, platform-specific in `androidMain`/`iosMain`
- Gradle module conventions: how to add dependencies via `libs.versions.toml`
- Package structure: `org.dermalyzer.<module>.<feature>`

#### 2.2 `ingredient-domain.md`

**Trigger**: Working with ingredient data, the analysis pipeline, or safety ratings

Contents:
- Ingredient data model: `name`, `aliases`, `safetyRating` (1-5 scale), `category` (preservative, fragrance, emulsifier, etc.), `description`, `concerns`, `alternatives`
- Safety rating scale: 1 = safe/beneficial, 2 = generally safe, 3 = moderate concern, 4 = use with caution, 5 = avoid
- Analysis pipeline flow: OCR text → ingredient tokenizer → DB lookup → AI fallback → aggregated result
- How to add new ingredients to the local database
- How the AI fallback prompt should be structured

#### 2.3 `feature-workflow.md`

**Trigger**: Adding a new end-to-end feature

Contents:
- Step-by-step checklist:
  1. Define data models in `shared/commonMain`
  2. Add business logic in `shared/commonMain`
  3. Add platform-specific implementations if needed (`expect`/`actual`)
  4. Build UI in `composeApp/commonMain`
  5. Add server endpoint in `server/` if needed
  6. Write tests at each layer
  7. Verify on Android, iOS, and server
- Common pitfalls and how to avoid them

#### 2.4 `testing-patterns.md`

**Trigger**: Writing or running tests

Contents:
- Shared code: `commonTest` with `kotlin.test` assertions
- Android: instrumented tests with AndroidX test, Compose UI tests
- Server: Ktor `testApplication` for endpoint testing
- What to test at each layer: shared (business logic, parsing), UI (component rendering, navigation), server (routes, responses)
- Running tests: `./gradlew` tasks for each module

#### 2.5 `ui-design-system.md`

**Trigger**: UI work, theming, building components

Contents:
- Material 3 theming: color scheme (health/nature-inspired palette), typography scale, shape tokens
- Reusable components: `IngredientCard`, `SafetyBadge` (color-coded 1-5), `ScanButton`, `ProductSummary`
- Compose patterns: state hoisting, `remember`/`LaunchedEffect` usage, navigation
- Responsive layout: phone vs tablet considerations
- Dark/light mode: use Material 3 dynamic color where supported

#### 2.6 `api-integration.md`

**Trigger**: Integrating external APIs or services

Contents:
- AI provider integration: server-side only (never expose API keys to client), structured prompts for ingredient analysis
- OCR integration: CameraX + ML Kit (Android), Vision framework (iOS) via `expect`/`actual`
- Ktor client patterns: how the mobile app calls the server
- Error handling: network failures, API rate limits, timeout handling
- API key management: environment variables on server, never in source code

#### 2.7 `database-data.md`

**Trigger**: Local data layer work, database schema, caching

Contents:
- SQLDelight setup for KMP: shared schema in `commonMain`, platform drivers in `androidMain`/`iosMain`
- Ingredient table schema: `ingredients(id, name, aliases, safety_rating, category, description, concerns, alternatives, source, updated_at)`
- Scan history table: `scans(id, product_name, image_path, ingredients_json, scanned_at)`
- Data migration strategy: SQLDelight migrations in `shared/src/commonMain/sqldelight/migrations/`
- Caching: cache AI analysis results locally, TTL-based invalidation
- Offline-first: app should work with local DB alone, AI is enhancement not requirement

## Verification

After implementation, verify:

1. `CLAUDE.md` is picked up by Claude Code (start a new conversation and confirm it's in context)
2. `README.md` renders correctly on GitHub (check markdown formatting)
3. `docs/architecture.md` accurately reflects the planned data flow
4. Each skill in `.claude/skills/` has valid frontmatter and is discoverable by Claude Code
5. Skills trigger appropriately when working on relevant tasks (test by starting tasks in each domain)
