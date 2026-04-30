package org.dermalyzer.feature.home.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class RecentScan(
    val id: Long,
    val productName: String,
    val brandName: String,
    val thumbnailUrl: String?,
    val overallSafetyRating: Int,
    val safetyLevel: SafetyLevel,
    val scannedAtEpochMillis: Long,
)
