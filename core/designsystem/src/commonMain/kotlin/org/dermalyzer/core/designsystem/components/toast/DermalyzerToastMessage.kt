package org.dermalyzer.core.designsystem.components.toast

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupProperties
import kotlinx.coroutines.delay

@Composable
fun DermalyzerToastMessage(
    message: String?,
    type: ToastType = ToastType.Normal,
    duration: ToastDuration = ToastDuration.MEDIUM,
    onDismiss: () -> Unit,
    alignTop: Boolean = true,
) {
    var cachedMessage by remember { mutableStateOf("") }
    var cachedType by remember { mutableStateOf(type) }

    LaunchedEffect(message, type) {
        if (message != null) {
            cachedMessage = message
            cachedType = type
        }
    }

    LaunchedEffect(message) {
        if (message != null) {
            delay(duration.millis)
            onDismiss()
        }
    }

    AnimatedVisibility(
        visible = message != null,
        enter = fadeIn(tween(300)) + slideInVertically(tween(300)) { if (alignTop) -it else it },
        exit = fadeOut(tween(200)) + slideOutVertically(tween(200)) { if (alignTop) -it else it },
    ) {
        Popup(
            alignment = if (alignTop) Alignment.TopCenter else Alignment.BottomCenter,
            properties = PopupProperties(focusable = false),
        ) {
            Box(
                contentAlignment = if (alignTop) Alignment.TopCenter else Alignment.BottomCenter,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 48.dp),
            ) {
                DermalyzerToastView(
                    message = cachedMessage,
                    type = cachedType,
                    modifier = Modifier.pointerInput(Unit) {
                        detectTapGestures { onDismiss() }
                    },
                )
            }
        }
    }
}
