package org.dermalyzer.feature.home.data.repository

import org.dermalyzer.core.domain.util.DataError
import org.dermalyzer.core.domain.util.Result
import org.dermalyzer.feature.home.domain.model.SubscriptionPlan
import org.dermalyzer.feature.home.domain.model.UserSubscriptionStatus
import org.dermalyzer.feature.home.domain.repository.SubscriptionRepository

class FakeSubscriptionRepository : SubscriptionRepository {

    override suspend fun getSubscriptionStatus(): Result<UserSubscriptionStatus, DataError> {
        return Result.Success(
            UserSubscriptionStatus(
                isSubscribed = false,
                currentPlanId = null,
                expiresAtEpochMillis = null,
            )
        )
    }

    override suspend fun getAvailablePlans(): Result<List<SubscriptionPlan>, DataError> {
        return Result.Success(
            listOf(
                SubscriptionPlan(
                    id = "monthly",
                    name = "Monthly",
                    priceDisplayText = "$4.99/month",
                    intervalMonths = 1,
                    features = listOf(
                        "Unlimited scans",
                        "Full ingredient analysis",
                        "Personalized recommendations",
                    ),
                    isPopular = false,
                ),
                SubscriptionPlan(
                    id = "annual",
                    name = "Annual",
                    priceDisplayText = "$29.99/year",
                    intervalMonths = 12,
                    features = listOf(
                        "Unlimited scans",
                        "Full ingredient analysis",
                        "Personalized recommendations",
                        "Priority AI analysis",
                        "Save 50%",
                    ),
                    isPopular = true,
                ),
            )
        )
    }
}
