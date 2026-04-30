package org.dermalyzer.feature.home.presentation

import org.dermalyzer.core.presentation.util.UiText

sealed interface HomeEvent {
    data object NavigateToScanner : HomeEvent
    data class NavigateToProductAnalysis(val scanId: Long) : HomeEvent
    data object NavigateToAllScans : HomeEvent
    data object OpenDrawer : HomeEvent
    data class ShowError(val message: UiText) : HomeEvent
}
