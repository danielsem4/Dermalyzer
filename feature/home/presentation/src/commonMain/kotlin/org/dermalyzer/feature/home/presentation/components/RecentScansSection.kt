package org.dermalyzer.feature.home.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dermalyzer.core.presentation.generated.resources.Res as CoreRes
import dermalyzer.core.presentation.generated.resources.view_all
import dermalyzer.feature.home.presentation.generated.resources.Res
import dermalyzer.feature.home.presentation.generated.resources.no_scans_empty_state
import dermalyzer.feature.home.presentation.generated.resources.recent_scans
import org.dermalyzer.feature.home.domain.model.RecentScan
import org.jetbrains.compose.resources.stringResource

@Composable
fun RecentScansSection(
    recentScans: List<RecentScan>,
    onScanClicked: (Long) -> Unit,
    onViewAllClicked: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = stringResource(Res.string.recent_scans),
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
            )
            TextButton(onClick = onViewAllClicked) {
                Text(
                    text = stringResource(CoreRes.string.view_all),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                )
            }
        }

        if (recentScans.isEmpty()) {
            Text(
                text = stringResource(Res.string.no_scans_empty_state),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(vertical = 24.dp),
            )
        } else {
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                recentScans.forEach { scan ->
                    RecentScanItem(
                        scan = scan,
                        onClick = { onScanClicked(scan.id) },
                    )
                }
            }
        }
    }
}
