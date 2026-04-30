package org.dermalyzer.auth.di

import org.dermalyzer.auth.data.repository.ExposedRefreshTokenRepository
import org.dermalyzer.auth.data.repository.ExposedUserRepository
import org.dermalyzer.auth.data.security.BcryptPasswordHasher
import org.dermalyzer.auth.data.security.JwtTokenProvider
import org.dermalyzer.auth.data.security.PasswordHasher
import org.dermalyzer.auth.data.service.AuthServiceImpl
import org.dermalyzer.auth.domain.repository.RefreshTokenRepository
import org.dermalyzer.auth.domain.repository.UserRepository
import org.dermalyzer.auth.domain.service.AuthService
import org.koin.dsl.module

val authModule = module {
    single { JwtTokenProvider(get()) }
    single<PasswordHasher> { BcryptPasswordHasher() }
    single<UserRepository> { ExposedUserRepository() }
    single<RefreshTokenRepository> { ExposedRefreshTokenRepository() }
    single<AuthService> { AuthServiceImpl(get(), get(), get(), get(), get()) }
}
