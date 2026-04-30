package org.dermalyzer

import androidx.compose.ui.window.ComposeUIViewController
import org.dermalyzer.di.initKoin

fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
    }
) {
    App()
}
