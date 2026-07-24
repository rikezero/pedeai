package com.rikezero.pedeai

import android.app.Application
import com.rikezero.pedeai.di.appModules
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class PedeAiApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@PedeAiApplication)
            modules(appModules)
        }
    }
}
