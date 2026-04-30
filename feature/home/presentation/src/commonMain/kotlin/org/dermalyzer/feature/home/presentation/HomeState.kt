package org.dermalyzer.feature.home.presentation

import org.dermalyzer.core.presentation.util.UiText
import org.dermalyzer.feature.home.domain.model.RecentScan
import org.dermalyzer.feature.home.domain.model.SubscriptionPlan
import org.dermalyzer.feature.home.domain.model.UserSubscriptionStatus

data class HomeState(
    val isLoading: Boolean = true,
    val searchQuery: String = "",
    val recentScans: List<RecentScan> = emptyList(),
    val subscriptionStatus: UserSubscriptionStatus = UserSubscriptionStatus(isSubscribed = false),
    val availablePlans: List<SubscriptionPlan> = emptyList(),
    val isSubscriptionDialogVisible: Boolean = false,
    val error: UiText? = null,
)
