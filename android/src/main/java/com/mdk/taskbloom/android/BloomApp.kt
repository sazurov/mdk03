
package com.mdk.taskbloom.android

import android.app.Application
import com.mdk.taskbloom.android.di.androidModule
import com.mdk.taskbloom.di.KoinInit
import com.russhwolf.settings.BuildConfig
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.logger.Level

class BloomApp : Application() {
    override fun onCreate() {
        super.onCreate()

        KoinInit().init {
            androidLogger(level = if (BuildConfig.DEBUG) Level.ERROR else Level.NONE)
            androidContext(androidContext = this@BloomApp)
            modules(
                listOf(
                    androidModule,
                ),
            )
        }
    }
}
