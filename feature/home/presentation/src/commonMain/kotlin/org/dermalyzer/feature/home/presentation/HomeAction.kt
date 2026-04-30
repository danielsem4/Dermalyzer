package org.dermalyzer.feature.home.presentation

sealed interface HomeAction {
    data class OnSearchQueryChanged(val query: String) : HomeAction
    data object OnScanButtonClicked : HomeAction
    data object OnMenuClicked : HomeAction
    data class OnRecentScanClicked(val scanId: Long) : HomeAction
    data object OnViewAllScansClicked : HomeAction
    data object OnDismissSubscriptionDialog : HomeAction
    data class OnSubscriptionPlanSelected(val planId: String) : HomeAction
}
