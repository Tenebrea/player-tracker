package com.playertracker

import android.app.Application
import com.playertracker.di.DataModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.annotation.KoinApplication
import org.koin.core.context.startKoin
import org.koin.plugin.module.dsl.startKoin

@KoinApplication
class TtrpgApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin<TtrpgApplication> {
            androidLogger()
            androidContext(this@TtrpgApplication)
        }
    }
}