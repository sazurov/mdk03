package com.mdk.taskbloom.di

import com.mdk.taskbloom.platform.DatabaseDriverFactory
import com.mdk.taskbloom.platform.MultiplatformSettingsWrapper
import com.mdk.taskbloom.platform.NotificationsManager
import org.koin.core.module.Module
import org.koin.dsl.module

actual fun platformModule(): Module = module {
    single { MultiplatformSettingsWrapper(context = get()).createSettings() }
    single { DatabaseDriverFactory(context = get()) }
    single { NotificationsManager(context = get()) }
}
