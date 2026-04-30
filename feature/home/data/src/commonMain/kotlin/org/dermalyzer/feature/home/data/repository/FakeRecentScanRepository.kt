package org.dermalyzer.feature.home.data.repository

import org.dermalyzer.core.domain.util.DataError
import org.dermalyzer.core.domain.util.Result
import org.dermalyzer.feature.home.domain.model.RecentScan
import org.dermalyzer.feature.home.domain.model.SafetyLevel
import org.dermalyzer.feature.home.domain.repository.RecentScanRepository

class FakeRecentScanRepository : RecentScanRepository {

    private val fakeScans = listOf(
        RecentScan(
            id = 1L,
            productName = "CeraVe Moisturizing Cream",
            brandName = "CeraVe",
            thumbnailUrl = null,
            overallSafetyRating = 1,
            safetyLevel = SafetyLevel.SAFE,
            scannedAtEpochMillis = 1714400000000L,
        ),
        RecentScan(
            id = 2L,
            productName = "The Ordinary Niacinamide 10%",
            brandName = "The Ordinary",
            thumbnailUrl = null,
            overallSafetyRating = 2,
            safetyLevel = SafetyLevel.GENERALLY_SAFE,
            scannedAtEpochMillis = 1714300000000L,
        ),
        RecentScan(
            id = 3L,
            productName = "Neutrogena Sunscreen SPF 70",
            brandName = "Neutrogena",
            thumbnailUrl = null,
            overallSafetyRating = 3,
            safetyLevel = SafetyLevel.MODERATE,
            scannedAtEpochMillis = 1714200000000L,
        ),
    )

    override suspend fun getRecentScans(limit: Int): Result<List<RecentScan>, DataError> {
        return Result.Success(fakeScans.take(limit))
    }
}
