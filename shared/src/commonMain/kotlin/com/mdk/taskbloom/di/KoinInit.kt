
package com.mdk.taskbloom.di

import com.mdk.taskbloom.di.platformModule
import org.koin.core.Koin
import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration

class KoinInit {
    fun init(appDeclaration: KoinAppDeclaration = {}): Koin {
        return startKoin {
            modules(
                listOf(
                    platformModule(),
                    commonModule(),
                    viewModelModule,
                ),
            )
            appDeclaration()
        }.koin
    }
}
