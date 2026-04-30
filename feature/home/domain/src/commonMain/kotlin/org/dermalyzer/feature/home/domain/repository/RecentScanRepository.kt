package org.dermalyzer.feature.home.domain.repository

import org.dermalyzer.core.domain.util.DataError
import org.dermalyzer.core.domain.util.Result
import org.dermalyzer.feature.home.domain.model.RecentScan

interface RecentScanRepository {
    suspend fun getRecentScans(limit: Int = 5): Result<List<RecentScan>, DataError>
}
