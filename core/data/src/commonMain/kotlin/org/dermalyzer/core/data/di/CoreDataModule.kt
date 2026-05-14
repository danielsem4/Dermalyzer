package org.dermalyzer.core.data.di

import com.russhwolf.settings.Settings
import io.ktor.client.HttpClient
import org.dermalyzer.core.data.networking.HttpClientFactory
import org.dermalyzer.core.data.session.SettingsSessionStorage
import org.dermalyzer.core.domain.session.SessionStorage
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

expect val platformCoreDataModule: Module

val coreDataModule = module {
    includes(platformCoreDataModule)

    single<HttpClient> {
        HttpClientFactory(get()).create(get())
    }

    single<Settings> { Settings() }
    singleOf(::SettingsSessionStorage) bind SessionStorage::class
}
