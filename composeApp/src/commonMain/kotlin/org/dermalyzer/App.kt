package org.dermalyzer

import androidx.compose.runtime.Composable
import org.dermalyzer.core.designsystem.theme.DermalyzerTheme
import org.dermalyzer.navigation.NavigationRoot

@Composable
fun App() {
    DermalyzerTheme {
        NavigationRoot()
    }
}
