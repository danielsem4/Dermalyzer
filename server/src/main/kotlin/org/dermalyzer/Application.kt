package org.dermalyzer

import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import org.dermalyzer.auth.data.security.JwtTokenProvider
import org.dermalyzer.auth.data.security.PasswordHasher
import org.dermalyzer.auth.domain.model.UserRole
import org.dermalyzer.auth.domain.repository.UserRepository
import org.dermalyzer.config.JwtConfig
import org.dermalyzer.db.DatabaseFactory
import org.dermalyzer.plugins.*
import org.koin.ktor.ext.inject

fun main() {
    embeddedServer(Netty, port = SERVER_PORT, host = "0.0.0.0", module = Application::module)
        .start(wait = true)
}

fun Application.module() {
    configureKoin()
    configureSerialization()
    configureStatusPages()

    val databaseFactory by inject<DatabaseFactory>()
    databaseFactory.init()

    val jwtConfig by inject<JwtConfig>()
    val jwtTokenProvider by inject<JwtTokenProvider>()
    configureAuthentication(jwtTokenProvider, jwtConfig)

    configureRouting()

    seedAdminUser()
}

private fun Application.seedAdminUser() {
    val adminEmail = System.getenv("ADMIN_EMAIL") ?: return
    val adminPassword = System.getenv("ADMIN_PASSWORD") ?: return

    val userRepository by inject<UserRepository>()
    val passwordHasher by inject<PasswordHasher>()

    kotlinx.coroutines.runBlocking {
        if (!userRepository.existsByRole(UserRole.ADMIN)) {
            userRepository.create(adminEmail, passwordHasher.hash(adminPassword), "", UserRole.ADMIN)
            log.info("Admin user seeded: $adminEmail")
        }
    }
}
