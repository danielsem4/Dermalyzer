package org.dermalyzer.core.designsystem.components.toast

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import org.dermalyzer.core.designsystem.theme.DermalyzerTheme

enum class ToastType {
    Normal, Success, Info, Warning, Error
}

enum class ToastDuration(val millis: Long) {
    SHORT(2000L),
    MEDIUM(3000L),
    LONG(5000L),
}

@Composable
fun DermalyzerToastView(
    message: String,
    type: ToastType,
    modifier: Modifier = Modifier,
) {
    val (backgroundColor, contentColor) = toastColors(type)
    val icon = toastIcon(type)

    Surface(
        shape = RoundedCornerShape(12.dp),
        color = backgroundColor,
        shadowElevation = 4.dp,
        modifier = modifier.wrapContentWidth(),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
        ) {
            icon?.let {
                Icon(
                    imageVector = it,
                    contentDescription = null,
                    tint = contentColor,
                    modifier = Modifier.size(20.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
            }
            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                color = contentColor,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun toastColors(type: ToastType): Pair<Color, Color> {
    val extended = DermalyzerTheme.extendedColors
    return when (type) {
        ToastType.Normal -> MaterialTheme.colorScheme.inverseSurface to MaterialTheme.colorScheme.inverseOnSurface
        ToastType.Success -> extended.safeBackground to extended.safeOnBackground
        ToastType.Info -> MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.onPrimaryContainer
        ToastType.Warning -> extended.warningBackground to extended.warningOnBackground
        ToastType.Error -> extended.dangerBackground to extended.dangerOnBackground
    }
}

private fun toastIcon(type: ToastType): ImageVector? = when (type) {
    ToastType.Normal -> null
    ToastType.Success -> Icons.Rounded.CheckCircle
    ToastType.Info -> Icons.Rounded.Info
    ToastType.Warning -> Icons.Rounded.Warning
    ToastType.Error -> Icons.Rounded.ErrorOutline
}
