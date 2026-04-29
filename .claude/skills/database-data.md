---
name: database-data
description: Use when working with the local database, Room/SQLDelight schema, data migrations, caching, or offline-first patterns
type: instruction
---

# Database & Data Layer

Reference: See `docs/architecture.md` for how the data layer fits into the analysis pipeline.

## Database Location

Database code follows the three-layer pattern:
- **Schema & repository interface** → `feature/ingredient/domain/`
- **Database implementation** → `feature/ingredient/data/` or `core/data/`
- **Platform drivers** → expect/actual in the data module's `androidMain`/`iosMain`

## Room Setup (Matching promsMultiplatform)

promsMultiplatform uses Room with a convention plugin. For Dermalyzer, add the Room convention plugin to `build-logic/convention/`:

### Dependencies to add to `gradle/libs.versions.toml`:

```toml
[versions]
room = "2.7.2"
ksp = "2.3.20-1.0.31"
sqlite = "2.5.0"

[libraries]
androidx-room-runtime = { module = "androidx.room:room-runtime", version.ref = "room" }
androidx-room-compiler = { module = "androidx.room:room-compiler", version.ref = "room" }
sqlite-bundled = { module = "androidx.sqlite:sqlite-bundled", version.ref = "sqlite" }

[plugins]
ksp = { id = "com.google.devtools.ksp", version.ref = "ksp" }
room = { id = "androidx.room", version.ref = "room" }
convention-room = { id = "org.dermalyzer.convention.room", version = "unspecified" }
```

### Room Convention Plugin

```kotlin
class RoomConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("com.google.devtools.ksp")
            pluginManager.apply("androidx.room")

            extensions.configure<RoomExtension> {
                schemaDirectory("$projectDir/schemas")
            }

            dependencies {
                "commonMainApi"(libs.findLibrary("androidx-room-runtime").get())
                "commonMainApi"(libs.findLibrary("sqlite-bundled").get())
                "kspAndroid"(libs.findLibrary("androidx-room-compiler").get())
                "kspIosSimulatorArm64"(libs.findLibrary("androidx-room-compiler").get())
                "kspIosArm64"(libs.findLibrary("androidx-room-compiler").get())
                "kspIosX64"(libs.findLibrary("androidx-room-compiler").get())
            }
        }
    }
}
```

## Ingredient Entity

```kotlin
@Entity(tableName = "ingredients")
data class IngredientEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val aliases: String,           // JSON list stored as text
    val safetyRating: Int,
    val category: String,
    val description: String,
    val concerns: String,          // JSON list stored as text
    val alternatives: String,      // JSON list stored as text
    val source: String = "local",
    val updatedAt: Long
)
```

## Scan History Entity

```kotlin
@Entity(tableName = "scans")
data class ScanEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val productName: String?,
    val imagePath: String?,
    val ingredientsJson: String,
    val overallSafetyScore: Double?,
    val scannedAt: Long
)
```

## DAO Pattern

```kotlin
@Dao
interface IngredientDao {
    @Query("SELECT * FROM ingredients WHERE name = :name COLLATE NOCASE")
    suspend fun getByName(name: String): IngredientEntity?

    @Query("SELECT * FROM ingredients WHERE category = :category")
    suspend fun getByCategory(category: String): List<IngredientEntity>

    @Upsert
    suspend fun upsert(ingredient: IngredientEntity)
}
```

## Repository Pattern

```kotlin
// feature/ingredient/domain
interface IngredientRepository {
    suspend fun getByName(name: String): Result<Ingredient, DataError.Local>
    suspend fun search(query: String): Result<List<Ingredient>, DataError.Local>
    suspend fun save(ingredient: Ingredient): Result<Unit, DataError.Local>
}

// feature/ingredient/data
class RoomIngredientRepository(
    private val dao: IngredientDao
) : IngredientRepository {
    override suspend fun getByName(name: String): Result<Ingredient, DataError.Local> {
        val entity = dao.getByName(name) ?: return Result.Failure(DataError.Local.NOT_FOUND)
        return Result.Success(entity.toIngredient())
    }
}
```

## Caching Strategy

- AI-analyzed ingredients → save to local DB with `source = "ai"`
- Subsequent lookups hit local DB first → no server call needed
- TTL-based: re-fetch if `updatedAt` is older than 30 days
- Scan history always stored locally

## Offline-First Principle

The app works fully with the local ingredient database. AI analysis via server is an enhancement, not a requirement:
- Ship with pre-populated ingredient data
- AI results cached locally for future offline use
- Network failures degrade gracefully: "Unknown ingredient — connect to analyze"
