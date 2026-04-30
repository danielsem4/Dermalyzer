package org.dermalyzer.core.designsystem.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Swap to a custom FontFamily (e.g. Rubik) by changing this single val
val DermalyzerFontFamily = FontFamily.Default

val DermalyzerTypography = Typography(
    // H1: Screen Titles — 24sp Bold
    headlineLarge = TextStyle(
        fontFamily = DermalyzerFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp,
        lineHeight = 32.sp,
    ),
    // H2: Section Titles — 18sp Bold
    headlineMedium = TextStyle(
        fontFamily = DermalyzerFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
        lineHeight = 26.sp,
    ),
    // H3: Card Titles — 14sp Bold
    headlineSmall = TextStyle(
        fontFamily = DermalyzerFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 14.sp,
        lineHeight = 20.sp,
    ),
    // Large title (navigation headers, etc.)
    titleLarge = TextStyle(
        fontFamily = DermalyzerFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
        lineHeight = 28.sp,
    ),
    titleMedium = TextStyle(
        fontFamily = DermalyzerFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 24.sp,
    ),
    titleSmall = TextStyle(
        fontFamily = DermalyzerFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 20.sp,
    ),
    // Body: Primary content — 14sp Regular
    bodyLarge = TextStyle(
        fontFamily = DermalyzerFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 22.sp,
    ),
    bodyMedium = TextStyle(
        fontFamily = DermalyzerFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp,
    ),
    // Micro-copy: Tags, timestamps — 12sp Medium
    bodySmall = TextStyle(
        fontFamily = DermalyzerFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp,
    ),
    // Button text
    labelLarge = TextStyle(
        fontFamily = DermalyzerFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 14.sp,
        lineHeight = 20.sp,
    ),
    labelMedium = TextStyle(
        fontFamily = DermalyzerFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp,
    ),
    // Micro-copy: Nav labels — 10sp
    labelSmall = TextStyle(
        fontFamily = DermalyzerFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 10.sp,
        lineHeight = 14.sp,
    ),
    // Display (kept for completeness)
    displayLarge = TextStyle(
        fontFamily = DermalyzerFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 32.sp,
        lineHeight = 40.sp,
    ),
    displayMedium = TextStyle(
        fontFamily = DermalyzerFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 28.sp,
        lineHeight = 36.sp,
    ),
    displaySmall = TextStyle(
        fontFamily = DermalyzerFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 24.sp,
        lineHeight = 32.sp,
    ),
)
