package com.main.thenewsapp

import android.app.Application
import com.main.thenewsapp.di.appModules
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class TheNewsApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@TheNewsApp)
            modules(appModules)
        }
    }
}