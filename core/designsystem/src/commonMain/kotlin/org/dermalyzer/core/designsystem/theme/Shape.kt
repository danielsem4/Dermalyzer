package org.dermalyzer.core.designsystem.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

val DermalyzerShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(16.dp),      // Cards & Inputs
    large = RoundedCornerShape(24.dp),       // Dialogs, bottom sheets
    extraLarge = RoundedCornerShape(32.dp),  // Primary action buttons (scanner)
)
