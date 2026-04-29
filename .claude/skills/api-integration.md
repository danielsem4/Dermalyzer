---
name: api-integration
description: Use when integrating external APIs — AI providers, OCR services, Ktor client/server, networking patterns, or error handling
type: instruction
---

# API Integration Patterns

Reference: See `docs/architecture.md` for server role and proxy pattern.

## Architecture Principle

**The mobile client never calls external APIs directly.** All external service calls go through the Ktor server. The server handles API key management, response caching, and rate limiting.

## Networking Layer (core:data)

All HTTP client code lives in `core/data/`. Follow the promsMultiplatform pattern:

### HttpClientFactory

```kotlin
// core/data/src/commonMain/
class HttpClientFactory {
    fun create(): HttpClient = HttpClient {
        install(ContentNegotiation) {
            json(Json { ignoreUnknownKeys = true })
        }
        install(HttpTimeout) {
            requestTimeoutMillis = 20_000
        }
    }
}
```

### Typed HTTP Extensions (core:data)

```kotlin
suspend inline fun <reified T> HttpClient.get(
    route: String,
    queryParams: Map<String, Any> = mapOf()
): Result<T, DataError.Remote>

suspend inline fun <reified Req, reified Res> HttpClient.post(
    route: String,
    body: Req
): Result<Res, DataError.Remote>
```

These return `Result<T, DataError.Remote>` — never raw responses or exceptions.

### Platform-Specific Error Handling (expect/actual)

```kotlin
// commonMain
expect suspend fun <T> platformSafeCall(block: suspend () -> T): Result<T, DataError.Remote>

// androidMain — catches Java exceptions (UnknownHostException, SocketTimeoutException)
// iosMain — catches DarwinHttpRequestException + NSURLError codes
```

## Error Handling (core:domain)

```kotlin
sealed interface DataError : Error {
    enum class Remote : DataError {
        BAD_REQUEST, UNAUTHORIZED, REQUEST_TIMEOUT, NO_INTERNET,
        SERIALIZATION_ERROR, SERVER_ERROR, UNKNOWN
    }
    enum class Local : DataError {
        DISK_FULL, NOT_FOUND, UNKNOWN
    }
}
```

## Feature Service Pattern

Each feature data module implements a service interface from its domain:

```kotlin
// feature/ingredient/domain
interface IngredientService {
    suspend fun analyzeIngredients(names: List<String>): Result<List<Ingredient>, DataError.Remote>
    suspend fun getIngredient(name: String): Result<Ingredient, DataError.Remote>
}

// feature/ingredient/data
class KtorIngredientService(private val client: HttpClient) : IngredientService {
    override suspend fun analyzeIngredients(names: List<String>): Result<List<Ingredient>, DataError.Remote> {
        return client.post<AnalyzeRequest, AnalyzeResponse>(
            route = "/analyze",
            body = AnalyzeRequest(ingredients = names)
        ).map { it.toIngredients() }
    }
}
```

## DI Wiring (Koin)

Each data module provides a Koin module:

```kotlin
// feature/ingredient/data/di/
val ingredientDataModule = module {
    singleOf(::KtorIngredientService) bind IngredientService::class
}
```

All modules are aggregated in `composeApp/src/commonMain/.../di/initKoin.kt`.

## Server Endpoints

The Ktor server in `server/` currently uses `embeddedServer(Netty)`. Planned endpoints:

```
POST /analyze     → { "ingredients": ["Aqua", "Glycerin"] } → analyzed results
GET  /ingredient/{name} → single ingredient lookup
```

## OCR Integration (Platform-Specific)

OCR runs on-device via expect/actual in `composeApp/`:

| Platform | Library | Source Set |
|----------|---------|-----------|
| Android | CameraX + ML Kit | `composeApp/src/androidMain/` |
| iOS | Vision framework | `composeApp/src/iosMain/` |

## API Key Management

- Server reads from: `System.getenv("AI_API_KEY")`
- Local dev: `.env` file (add to `.gitignore`)
- **Never** commit API keys or embed them in the mobile app
