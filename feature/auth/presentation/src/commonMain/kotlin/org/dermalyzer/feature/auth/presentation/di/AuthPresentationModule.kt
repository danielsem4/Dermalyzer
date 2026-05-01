package org.dermalyzer.feature.auth.presentation.di

import org.dermalyzer.feature.auth.presentation.login.LoginViewModel
import org.dermalyzer.feature.auth.presentation.register.RegisterViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val authPresentationModule = module {
    viewModelOf(::LoginViewModel)
    viewModelOf(::RegisterViewModel)
}
