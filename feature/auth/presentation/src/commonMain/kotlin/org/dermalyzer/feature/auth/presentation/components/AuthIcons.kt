package org.dermalyzer.feature.auth.presentation.components

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

object AuthIcons {

    val Google: ImageVector by lazy {
        ImageVector.Builder(
            name = "Google",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF4285F4)),
            ) {
                moveTo(22.56f, 12.25f)
                curveToRelative(0f, -0.78f, -0.07f, -1.53f, -0.2f, -2.25f)
                lineTo(12f, 10f)
                lineToRelative(0f, 4.26f)
                lineToRelative(5.92f, 0f)
                curveToRelative(-0.26f, 1.37f, -1.04f, 2.53f, -2.21f, 3.31f)
                lineToRelative(0f, 2.77f)
                lineToRelative(3.57f, 0f)
                curveToRelative(2.08f, -1.92f, 3.28f, -4.74f, 3.28f, -8.09f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF34A853)),
            ) {
                moveTo(12f, 23f)
                curveToRelative(2.97f, 0f, 5.46f, -0.98f, 7.28f, -2.66f)
                lineToRelative(-3.57f, -2.77f)
                curveToRelative(-0.98f, 0.66f, -2.23f, 1.06f, -3.71f, 1.06f)
                curveToRelative(-2.86f, 0f, -5.29f, -1.93f, -6.16f, -4.53f)
                lineTo(2.18f, 14.1f)
                lineToRelative(0f, 2.84f)
                curveTo(3.99f, 20.53f, 7.7f, 23f, 12f, 23f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFFFBBC05)),
            ) {
                moveTo(5.84f, 14.09f)
                curveToRelative(-0.22f, -0.66f, -0.35f, -1.36f, -0.35f, -2.09f)
                reflectiveCurveToRelative(0.13f, -1.43f, 0.35f, -2.09f)
                lineTo(5.84f, 7.07f)
                lineTo(2.18f, 7.07f)
                curveTo(1.43f, 8.55f, 1f, 10.22f, 1f, 12f)
                reflectiveCurveToRelative(0.43f, 3.45f, 1.18f, 4.93f)
                lineToRelative(3.66f, -2.84f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFFEA4335)),
            ) {
                moveTo(12f, 5.38f)
                curveToRelative(1.62f, 0f, 3.06f, 0.56f, 4.21f, 1.64f)
                lineToRelative(3.15f, -3.15f)
                curveTo(17.45f, 2.09f, 14.97f, 1f, 12f, 1f)
                curveTo(7.7f, 1f, 3.99f, 3.47f, 2.18f, 7.07f)
                lineToRelative(3.66f, 2.84f)
                curveTo(6.71f, 7.31f, 9.14f, 5.38f, 12f, 5.38f)
                close()
            }
        }.build()
    }

    val Apple: ImageVector by lazy {
        ImageVector.Builder(
            name = "Apple",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                pathFillType = PathFillType.NonZero,
            ) {
                moveTo(17.05f, 20.28f)
                curveToRelative(-0.98f, 0.95f, -2.05f, 0.88f, -3.08f, 0.4f)
                curveToRelative(-1.09f, -0.5f, -2.08f, -0.48f, -3.24f, 0f)
                curveToRelative(-1.44f, 0.62f, -2.2f, 0.44f, -3.06f, -0.4f)
                curveTo(2.79f, 15.25f, 3.51f, 7.59f, 9.05f, 7.31f)
                curveToRelative(1.35f, 0.07f, 2.29f, 0.74f, 3.08f, 0.8f)
                curveToRelative(1.18f, -0.24f, 2.31f, -0.93f, 3.57f, -0.84f)
                curveToRelative(1.51f, 0.12f, 2.65f, 0.72f, 3.4f, 1.8f)
                curveToRelative(-3.12f, 1.87f, -2.38f, 5.98f, 0.48f, 7.13f)
                curveToRelative(-0.57f, 1.5f, -1.31f, 2.99f, -2.54f, 4.09f)
                close()
                moveTo(12.03f, 7.25f)
                curveToRelative(-0.15f, -2.23f, 1.66f, -4.07f, 3.74f, -4.25f)
                curveToRelative(0.29f, 2.58f, -2.34f, 4.5f, -3.74f, 4.25f)
                close()
            }
        }.build()
    }
}
