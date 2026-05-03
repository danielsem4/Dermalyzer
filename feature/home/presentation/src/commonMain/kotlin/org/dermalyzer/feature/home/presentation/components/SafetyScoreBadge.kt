package org.dermalyzer.feature.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import dermalyzer.feature.home.presentation.generated.resources.Res
import dermalyzer.feature.home.presentation.generated.resources.safety_avoid
import dermalyzer.feature.home.presentation.generated.resources.safety_caution
import dermalyzer.feature.home.presentation.generated.resources.safety_good
import dermalyzer.feature.home.presentation.generated.resources.safety_moderate
import dermalyzer.feature.home.presentation.generated.resources.safety_safe
import org.dermalyzer.core.designsystem.theme.DermalyzerTheme
import org.dermalyzer.feature.home.domain.model.SafetyLevel
import org.jetbrains.compose.resources.stringResource

@Composable
fun SafetyScoreBadge(
    safetyLevel: SafetyLevel,
    modifier: Modifier = Modifier,
) {
    val extended = DermalyzerTheme.extendedColors

    val (backgroundColor, textColor, labelRes) = when (safetyLevel) {
        SafetyLevel.SAFE -> Triple(extended.safeBackground, extended.safeOnBackground, Res.string.safety_safe)
        SafetyLevel.GENERALLY_SAFE -> Triple(extended.safeBackground, extended.safeOnBackground, Res.string.safety_good)
        SafetyLevel.MODERATE -> Triple(extended.warningBackground, extended.warningOnBackground, Res.string.safety_moderate)
        SafetyLevel.CAUTION -> Triple(extended.dangerBackground, extended.dangerOnBackground, Res.string.safety_caution)
        SafetyLevel.AVOID -> Triple(extended.dangerBackground, extended.dangerOnBackground, Res.string.safety_avoid)
    }

    Text(
        text = stringResource(labelRes),
        style = MaterialTheme.typography.labelMedium,
        color = textColor,
        modifier = modifier
            .clip(MaterialTheme.shapes.small)
            .background(backgroundColor)
            .padding(horizontal = 8.dp, vertical = 4.dp),
    )
}
