---
name: testing-patterns
description: Use when writing or running tests for any layer — domain, data, presentation, or server
type: instruction
---

# Testing Patterns

## Test Infrastructure by Layer

| Layer | Framework | Location | Plugin |
|-------|-----------|----------|--------|
| Domain | `kotlin.test` | `feature/*/domain/src/commonTest/` | convention.kmp.library (includes kotlin-test) |
| Data | `kotlin.test` | `feature/*/data/src/commonTest/` | convention.cmp.feature |
| Presentation | Compose testing | `feature/*/presentation/src/commonTest/` | convention.cmp.feature |
| Core | `kotlin.test` | `core/*/src/commonTest/` | varies by core module |
| Server | Ktor test host | `server/src/test/` | manual (Ktor plugin) |

## Running Tests

```bash
# All tests across all modules
./gradlew check

# Core module tests
./gradlew :core:domain:allTests
./gradlew :core:data:allTests

# Feature module tests (example: ingredient)
./gradlew :feature:ingredient:domain:allTests
./gradlew :feature:ingredient:data:allTests
./gradlew :feature:ingredient:presentation:allTests

# Server tests
./gradlew :server:test

# Android-specific
./gradlew :composeApp:testDebugUnitTest
```

## Domain Layer Tests (commonTest)

Domain tests are pure Kotlin — no framework dependencies, no mocking needed.

```kotlin
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class IngredientTokenizerTest {
    @Test
    fun parsesCommaDelimitedIngredients() {
        val result = tokenize("Aqua, Glycerin, Tocopherol")
        assertEquals(3, result.size)
    }
}
```

### What to test in domain:
- Tokenizer / INCI parser
- Safety rating aggregation
- Alias normalization
- Use case logic
- Result type handling

## Data Layer Tests

Test repository implementations, DTO mapping, and service calls.

```kotlin
class KtorIngredientServiceTest {
    @Test
    fun mapsResponseToIngredient() {
        val dto = IngredientDto(name = "Glycerin", safetyRating = 1, ...)
        val result = dto.toIngredient()
        assertIs<Ingredient>(result)
    }
}
```

### What to test in data:
- DTO → domain model mapping
- Repository implementation logic
- Error handling (network errors → DataError)

## Presentation Layer Tests

Test ViewModels and Compose UI components.

```kotlin
class ScanViewModelTest {
    @Test
    fun initialStateIsIdle() {
        val viewModel = ScanViewModel(...)
        assertEquals(ScanState.Idle, viewModel.state.value)
    }
}
```

### What to test in presentation:
- ViewModel state transitions
- Action handling
- Event emission
- Component rendering (with Compose test APIs)

## Server Tests (Ktor)

```kotlin
import io.ktor.client.request.*
import io.ktor.http.*
import io.ktor.server.testing.*
import kotlin.test.Test
import kotlin.test.assertEquals

class ApplicationTest {
    @Test
    fun testAnalyzeEndpoint() = testApplication {
        application { module() }
        client.get("/").apply {
            assertEquals(HttpStatusCode.OK, status)
        }
    }
}
```

## Testing Principles

- **Domain-first testing**: Most logic should be testable in `commonTest` without platform deps
- **Use Result type**: Test both Success and Failure paths
- **No mocking platform code**: If you need mocks, the interface boundary may be wrong
- **Convention plugins include test deps**: `convention.kmp.library` adds `kotlin-test` to `commonTest`
