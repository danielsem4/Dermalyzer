package org.dermalyzer

import android.app.Application
import org.dermalyzer.di.initKoin
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger

class DermalyzerApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidLogger()
            androidContext(this@DermalyzerApplication)
        }
    }
}
