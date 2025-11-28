package com.mdk.taskbloom.di

import com.mdk.taskbloom.core.data.adapter.colorAdapter
import com.mdk.taskbloom.core.data.adapter.consumedFocusTimeAdapter
import com.mdk.taskbloom.core.data.adapter.consumedLongBreakTimeAdapter
import com.mdk.taskbloom.core.data.adapter.consumedShortBreakTimeAdapter
import com.mdk.taskbloom.core.data.adapter.currentAdapter
import com.mdk.taskbloom.core.data.adapter.currentCycleAdapter
import com.mdk.taskbloom.core.data.adapter.focusSessionsAdapter
import com.mdk.taskbloom.core.data.adapter.idAdapter
import com.mdk.taskbloom.core.data.local.setting.PreferenceManager
import com.mdk.taskbloom.core.data.repository.settings.SettingsRepositoryImpl
import com.mdk.taskbloom.core.data.repository.tasks.TasksRepositoryImpl
import com.mdk.taskbloom.core.domain.repository.settings.SettingsRepository
import com.mdk.taskbloom.core.domain.repository.tasks.TasksRepository
import com.mdk.taskbloom.database.BloomDatabase
import com.mdk.taskbloom.platform.DatabaseDriverFactory
import database.TaskEntity
import org.koin.core.module.Module
import org.koin.dsl.module

fun commonModule() = module {
    /**
     * Database
     */
    single<BloomDatabase> {
        BloomDatabase(
            driver = get<DatabaseDriverFactory>().createDriver(),
            taskEntityAdapter = TaskEntity.Adapter(
                idAdapter = idAdapter,
                colorAdapter = colorAdapter,
                consumedFocusTimeAdapter = consumedFocusTimeAdapter,
                consumedLongBreakTimeAdapter = consumedLongBreakTimeAdapter,
                consumedShortBreakTimeAdapter = consumedShortBreakTimeAdapter,
                currentAdapter = currentAdapter,
                currentCycleAdapter = currentCycleAdapter,
                focusSessionsAdapter = focusSessionsAdapter,
            ),
        )
    }
    /**
     * Multiplatform-Settings
     */
    single<PreferenceManager> {
        PreferenceManager(settings = get())
    }

    /**
     * Repositories
     */
    single<SettingsRepository> {
        SettingsRepositoryImpl(
            preferenceManager = get(),
        )
    }

    single<TasksRepository> {
        TasksRepositoryImpl(
            bloomDatabase = get(),
        )
    }
}

expect fun platformModule(): Module
