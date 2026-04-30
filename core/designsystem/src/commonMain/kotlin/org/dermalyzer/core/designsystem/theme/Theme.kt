package org.dermalyzer.core.designsystem.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

// ── Extended Colors (beyond Material 3) ─────────────────────

@Immutable
data class ExtendedColors(
    val safeBackground: Color,
    val safeOnBackground: Color,
    val warningBackground: Color,
    val warningOnBackground: Color,
    val dangerBackground: Color,
    val dangerOnBackground: Color,
    val border: Color,
)

val LightExtendedColors = ExtendedColors(
    safeBackground = SafeBackgroundLight,
    safeOnBackground = SafeOnBackgroundLight,
    warningBackground = WarningBackgroundLight,
    warningOnBackground = WarningOnBackgroundLight,
    dangerBackground = DangerBackgroundLight,
    dangerOnBackground = DangerOnBackgroundLight,
    border = LightGrayBorder,
)

val DarkExtendedColors = ExtendedColors(
    safeBackground = SafeBackgroundDark,
    safeOnBackground = SafeOnBackgroundDark,
    warningBackground = WarningBackgroundDark,
    warningOnBackground = WarningOnBackgroundDark,
    dangerBackground = DangerBackgroundDark,
    dangerOnBackground = DangerOnBackgroundDark,
    border = DarkBorder,
)

val LocalExtendedColors = staticCompositionLocalOf { LightExtendedColors }

// ── Material 3 Color Schemes ────────────────────────────────

val LightColorScheme: ColorScheme = lightColorScheme(
    primary = SageGreen,
    onPrimary = PureWhite,
    primaryContainer = SageContainerLight,
    onPrimaryContainer = OnSageContainerLight,
    secondary = SlateGray,
    onSecondary = PureWhite,
    secondaryContainer = SecondaryContainerLight,
    onSecondaryContainer = CharcoalGray,
    background = OffWhite,
    onBackground = CharcoalGray,
    surface = PureWhite,
    onSurface = CharcoalGray,
    surfaceVariant = OffWhite,
    onSurfaceVariant = SlateGray,
    outline = LightGrayBorder,
    outlineVariant = OutlineVariantLight,
    error = DangerOnBackgroundLight,
    onError = PureWhite,
    errorContainer = DangerBackgroundLight,
    onErrorContainer = DangerOnBackgroundLight,
)

val DarkColorScheme: ColorScheme = darkColorScheme(
    primary = LightSage,
    onPrimary = DeepNavy,
    primaryContainer = SageContainerDark,
    onPrimaryContainer = OnSageContainerDark,
    secondary = DimmedSlate,
    onSecondary = DeepNavy,
    secondaryContainer = SecondaryContainerDark,
    onSecondaryContainer = LightGrayText,
    background = DeepNavy,
    onBackground = LightGrayText,
    surface = DarkSurface,
    onSurface = LightGrayText,
    surfaceVariant = DarkSurface,
    onSurfaceVariant = DimmedSlate,
    outline = DarkBorder,
    outlineVariant = OutlineVariantDark,
    error = DangerOnBackgroundDark,
    onError = DeepNavy,
    errorContainer = DangerBackgroundDark,
    onErrorContainer = DangerOnBackgroundDark,
)

// ── Accessor for extended colors ────────────────────────────

object DermalyzerTheme {
    val extendedColors: ExtendedColors
        @Composable
        get() = LocalExtendedColors.current
}
