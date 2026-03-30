package com.mdk.taskbloom.di

import org.koin.androidx.viewmodel.dsl.viewModelOf
import org.koin.dsl.module
import com.mdk.taskbloom.feature.home.HomeViewModel
import com.mdk.taskbloom.feature.addtask.AddTaskViewModel
import com.mdk.taskbloom.feature.calendar.CalendarViewModel
import com.mdk.taskbloom.feature.onboarding.OnboardingViewModel
import com.mdk.taskbloom.feature.settings.SettingsViewModel
import com.mdk.taskbloom.feature.statistics.StatisticsViewModel
import com.mdk.taskbloom.feature.taskprogress.TaskProgressViewModel
import com.mdk.taskbloom.main.MainViewModel

actual val viewModelModule = module {
    viewModelOf(::HomeViewModel)
    viewModelOf(::AddTaskViewModel)
    viewModelOf(::CalendarViewModel)
    viewModelOf(::OnboardingViewModel)
    viewModelOf(::SettingsViewModel)
    viewModelOf(::StatisticsViewModel)
    viewModelOf(::TaskProgressViewModel)
    viewModelOf(::MainViewModel)
}
