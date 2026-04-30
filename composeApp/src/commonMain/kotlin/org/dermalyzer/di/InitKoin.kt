package org.dermalyzer.di

import org.dermalyzer.feature.home.data.di.homeDataModule
import org.dermalyzer.feature.home.presentation.di.homePresentationModule
import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.dsl.KoinAppDeclaration

fun initKoin(
    platformModules: List<Module> = emptyList(),
    appDeclaration: KoinAppDeclaration = {},
) {
    startKoin {
        appDeclaration()
        modules(
            homeDataModule,
            homePresentationModule,
            *platformModules.toTypedArray(),
        )
    }
}
