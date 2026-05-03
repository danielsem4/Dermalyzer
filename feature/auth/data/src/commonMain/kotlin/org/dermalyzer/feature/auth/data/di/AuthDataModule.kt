package org.dermalyzer.feature.auth.data.di

import org.dermalyzer.feature.auth.data.repository.KtorAuthRepository
import org.dermalyzer.feature.auth.domain.repository.AuthRepository
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val authDataModule = module {
    singleOf(::KtorAuthRepository) bind AuthRepository::class
}
