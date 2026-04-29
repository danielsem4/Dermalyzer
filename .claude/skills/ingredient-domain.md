---
name: ingredient-domain
description: Use when working with ingredient data, the analysis pipeline, safety ratings, or INCI parsing
type: instruction
---

# Ingredient Domain Knowledge

Reference: See `docs/architecture.md` for the full data flow and analysis engine design.

## Module Location

Ingredient domain models and interfaces live in a feature module following the three-layer pattern:

```
feature/ingredient/
  domain/       → Ingredient model, IngredientRepository interface, use cases
  data/         → Database implementation, AI service client, DTOs, mappers
  presentation/ → IngredientCard, SafetyBadge, ingredient detail screens
```

Core shared types (Result, DataError) live in `core/domain/`.

## Ingredient Data Model

```kotlin
// feature/ingredient/domain
data class Ingredient(
    val id: Long,
    val name: String,
    val aliases: List<String>,
    val safetyRating: Int,          // 1-5 scale
    val category: IngredientCategory,
    val description: String,
    val concerns: List<String>,
    val alternatives: List<String>
)

enum class IngredientCategory {
    PRESERVATIVE, FRAGRANCE, EMULSIFIER, SURFACTANT,
    HUMECTANT, EMOLLIENT, ACTIVE, COLORANT,
    SOLVENT, THICKENER, ANTIOXIDANT, OTHER
}
```

## Safety Rating Scale

| Rating | Label | Description | Example |
|--------|-------|-------------|---------|
| 1 | Safe / Beneficial | Well-studied, beneficial | Aloe vera, glycerin |
| 2 | Generally Safe | Common at normal concentrations | Most preservatives |
| 3 | Moderate Concern | May cause issues for some | Some fragrances, sulfates |
| 4 | Use with Caution | Known sensitizers | High-% retinol, essential oils |
| 5 | Avoid | Banned or harmful | Formaldehyde releasers |

## INCI Format Parsing

INCI (International Nomenclature of Cosmetic Ingredients) rules:
- **Comma-separated**, descending order of concentration
- **Parenthetical sub-ingredients**: `Fragrance (Limonene, Linalool)`
- **Latin/scientific names**: Aqua = Water, Tocopherol = Vitamin E
- Below 1% concentration: any order

### Tokenizer rules:
1. Split by commas
2. Trim whitespace
3. Handle parenthetical groups (associate with parent)
4. Normalize common aliases
5. Strip concentration percentages if present

The tokenizer is pure Kotlin — lives in `feature/ingredient/domain/` (commonMain).

## Analysis Pipeline

```
OCR Text → Tokenizer → List<String>
    ↓
For each ingredient:
    1. Normalize name → DB lookup
    2. Found? → use local data
    3. Not found? → send to server (AI fallback)
    ↓
Aggregate → ScanResult
```

## Result Type (core:domain)

All repository and service calls use the shared Result type:

```kotlin
// core/domain/util/Result.kt
sealed interface Result<out D, out E: Error> {
    data class Success<out D>(val data: D) : Result<D, Nothing>
    data class Failure<out E: Error>(val error: E) : Result<Nothing, E>
}
```

Repository methods return `Result<Data, DataError>`, not raw values or exceptions.

## AI Fallback Prompt Structure

When the server queries an AI provider for unknown ingredients:
1. Provide ingredient name + context (surrounding ingredients, product type)
2. Request: safety rating (1-5), category, plain-language description, concerns, alternatives
3. Response format must match `Ingredient` data model
4. Instruct AI to indicate uncertainty rather than guessing
