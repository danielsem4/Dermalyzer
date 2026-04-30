package org.dermalyzer.feature.home.data.di

import org.dermalyzer.feature.home.data.repository.FakeRecentScanRepository
import org.dermalyzer.feature.home.data.repository.FakeSubscriptionRepository
import org.dermalyzer.feature.home.domain.repository.RecentScanRepository
import org.dermalyzer.feature.home.domain.repository.SubscriptionRepository
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val homeDataModule = module {
    singleOf(::FakeRecentScanRepository) bind RecentScanRepository::class
    singleOf(::FakeSubscriptionRepository) bind SubscriptionRepository::class
}
