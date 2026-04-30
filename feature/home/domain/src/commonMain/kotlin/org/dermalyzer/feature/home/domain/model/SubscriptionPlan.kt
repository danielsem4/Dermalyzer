package org.dermalyzer.feature.home.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class SubscriptionPlan(
    val id: String,
    val name: String,
    val priceDisplayText: String,
    val intervalMonths: Int,
    val features: List<String>,
    val isPopular: Boolean = false,
)
