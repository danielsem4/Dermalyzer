package org.dermalyzer.plugins

import io.ktor.server.application.*
import org.dermalyzer.auth.di.authModule
import org.dermalyzer.config.DatabaseConfig
import org.dermalyzer.config.JwtConfig
import org.dermalyzer.db.DatabaseFactory
import org.koin.dsl.module
import org.koin.ktor.plugin.Koin
import org.koin.logger.slf4jLogger

fun Application.configureKoin() {
    install(Koin) {
        slf4jLogger()
        modules(serverModule, authModule)
    }
}

val serverModule = module {
    single { DatabaseConfig.fromEnvironment() }
    single { JwtConfig.fromEnvironment() }
    single { DatabaseFactory(get()) }
}
