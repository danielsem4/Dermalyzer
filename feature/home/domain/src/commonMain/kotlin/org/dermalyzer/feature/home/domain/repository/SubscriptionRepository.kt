package org.dermalyzer.feature.home.domain.repository

import org.dermalyzer.core.domain.util.DataError
import org.dermalyzer.core.domain.util.Result
import org.dermalyzer.feature.home.domain.model.SubscriptionPlan
import org.dermalyzer.feature.home.domain.model.UserSubscriptionStatus

interface SubscriptionRepository {
    suspend fun getSubscriptionStatus(): Result<UserSubscriptionStatus, DataError>
    suspend fun getAvailablePlans(): Result<List<SubscriptionPlan>, DataError>
}
