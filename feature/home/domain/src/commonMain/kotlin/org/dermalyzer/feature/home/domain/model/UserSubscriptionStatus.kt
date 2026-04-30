package org.dermalyzer.feature.home.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class UserSubscriptionStatus(
    val isSubscribed: Boolean,
    val currentPlanId: String? = null,
    val expiresAtEpochMillis: Long? = null,
)
