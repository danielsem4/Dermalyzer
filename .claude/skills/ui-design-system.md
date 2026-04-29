---
name: ui-design-system
description: Use when building UI components, theming, working with Compose Multiplatform, or Material 3
type: instruction
---

# UI Design System

## Module Location

Theme and shared components live in `core/designsystem/` (uses `convention.cmp.library`).
Screen-level UI lives in each feature's `presentation/` module (uses `convention.cmp.feature`).

```
core/designsystem/src/commonMain/kotlin/org/dermalyzer/core/designsystem/
  theme/       → DermalyzerTheme, Color, Typography
  components/  → Shared components (SafetyBadge, IngredientCard, etc.)

feature/scan/presentation/src/commonMain/kotlin/org/dermalyzer/feature/scan/presentation/
  screens/     → ScanScreen, ResultsScreen
  viewmodel/   → ScanViewModel, ScanState, ScanAction, ScanEvent
  navigation/  → ScanGraphRoutes
```

## Material 3 Theme

The app uses Material 3 (`compose-material3`). Define `DermalyzerTheme` in `core/designsystem/`:

### Color Palette (Health / Nature inspired)

| Role | Light | Dark | Rationale |
|------|-------|------|-----------|
| Primary | Teal/green | Lighter teal | Trust, health |
| Secondary | Warm amber | Softer amber | Approachability |
| Error | Red | Lighter red | Danger/concern |

Safety badge colors map to the 1-5 rating scale:
- 1 (Safe): Green
- 2 (Generally Safe): Light green / lime
- 3 (Moderate): Yellow / amber
- 4 (Caution): Orange
- 5 (Avoid): Red

### Theme Files
- `Theme.kt` — `DermalyzerTheme` composable wrapping `MaterialTheme`
- `Color.kt` — Color definitions (light + dark)
- `Type.kt` — Typography scale

## MVVM/MVI Pattern (from promsMultiplatform)

Every feature presentation module follows this pattern:

```kotlin
// State — immutable data class
data class ScanState(
    val isScanning: Boolean = false,
    val ingredients: List<AnalyzedIngredient> = emptyList(),
    val error: UiText? = null
)

// Action — sealed interface for user input
sealed interface ScanAction {
    data object StartScan : ScanAction
    data class AnalyzeText(val ocrText: String) : ScanAction
}

// Event — sealed interface for one-time navigation/side effects
sealed interface ScanEvent {
    data class NavigateToResults(val scanId: Long) : ScanEvent
    data class ShowError(val message: UiText) : ScanEvent
}

// ViewModel
class ScanViewModel(
    private val analyzeIngredientsUseCase: AnalyzeIngredientsUseCase
) : ViewModel() {
    private val _state = MutableStateFlow(ScanState())
    val state = _state.asStateFlow()

    private val _events = Channel<ScanEvent>()
    val events = _events.receiveAsFlow()

    fun onAction(action: ScanAction) {
        when (action) {
            ScanAction.StartScan -> { /* ... */ }
            is ScanAction.AnalyzeText -> { /* ... */ }
        }
    }
}
```

## Type-Safe Navigation (from promsMultiplatform)

Each feature defines serializable route objects:

```kotlin
interface ScanGraphRoutes {
    @Serializable data object Graph : ScanGraphRoutes
    @Serializable data object Scanner : ScanGraphRoutes
    @Serializable data class Results(val scanId: Long) : ScanGraphRoutes
}
```

All feature graphs are composed in `NavigationRoot.kt` in `composeApp/`.

## Compose Patterns

### State hoisting
```kotlin
@Composable
fun IngredientCard(
    ingredient: AnalyzedIngredient,
    expanded: Boolean,
    onToggleExpand: () -> Unit,
    modifier: Modifier = Modifier
)
```

### ViewModel integration
```kotlin
@Composable
fun ScanScreen(viewModel: ScanViewModel = koinViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    // ...
}
```

### Side effects
- `LaunchedEffect` for one-time effects
- `rememberCoroutineScope` for user-triggered async work

## UiText (core:presentation)

```kotlin
sealed interface UiText {
    data class DynamicString(val text: String) : UiText
    data class StringResource(val resId: Int) : UiText
}
```

Use for: error messages, user-facing strings that may come from either code or resources. Convert `DataError` → `UiText` via extension function.

## Layout Patterns

- `Scaffold` for screen structure (top bar, FAB, content)
- `LazyColumn` for scrollable ingredient lists
- Phone-first, responsive column widths for tablet
- Dark/light mode via Material 3 dynamic color
