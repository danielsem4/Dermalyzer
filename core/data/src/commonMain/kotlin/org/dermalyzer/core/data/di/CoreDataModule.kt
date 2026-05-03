package org.dermalyzer.core.data.di

import io.ktor.client.HttpClient
import org.dermalyzer.core.data.networking.BASE_URL
import org.dermalyzer.core.data.networking.createHttpClient
import org.koin.dsl.module

val coreDataModule = module {
    single<HttpClient> { createHttpClient(BASE_URL) }
}
