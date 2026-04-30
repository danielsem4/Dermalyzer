package org.dermalyzer.feature.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import org.dermalyzer.core.designsystem.theme.DermalyzerTheme
import org.dermalyzer.feature.home.domain.model.SafetyLevel

@Composable
fun SafetyScoreBadge(
    safetyLevel: SafetyLevel,
    modifier: Modifier = Modifier,
) {
    val extended = DermalyzerTheme.extendedColors

    val (backgroundColor, textColor, label) = when (safetyLevel) {
        SafetyLevel.SAFE -> Triple(extended.safeBackground, extended.safeOnBackground, "Safe")
        SafetyLevel.GENERALLY_SAFE -> Triple(extended.safeBackground, extended.safeOnBackground, "Good")
        SafetyLevel.MODERATE -> Triple(extended.warningBackground, extended.warningOnBackground, "Moderate")
        SafetyLevel.CAUTION -> Triple(extended.dangerBackground, extended.dangerOnBackground, "Caution")
        SafetyLevel.AVOID -> Triple(extended.dangerBackground, extended.dangerOnBackground, "Avoid")
    }

    Text(
        text = label,
        style = MaterialTheme.typography.labelMedium,
        color = textColor,
        modifier = modifier
            .clip(MaterialTheme.shapes.small)
            .background(backgroundColor)
            .padding(horizontal = 8.dp, vertical = 4.dp),
    )
}
