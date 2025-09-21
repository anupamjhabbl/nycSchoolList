package com.example.lifeminetechcityapp.application

import android.app.Application
import com.example.lifeminetechcityapp.common.di_modules.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

/**
 * Base [Application] class for the LifemineTechCityApp.
 * This class is responsible for initializing application-wide components
 */
class CityAppBaseApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {   // Initializing koin
            androidContext(this@CityAppBaseApplication)
            androidLogger()
            modules(appModule)
        }
    }
}
