package com.mdk.taskbloom.core.presentation.navigation

import activetrack.shared.generated.resources.Res
import activetrack.shared.generated.resources.add_filled
import activetrack.shared.generated.resources.calendar_filled
import activetrack.shared.generated.resources.calendar_outlined
import activetrack.shared.generated.resources.home_filled
import activetrack.shared.generated.resources.home_outlined
import activetrack.shared.generated.resources.settings_filled
import activetrack.shared.generated.resources.settings_outlined
import activetrack.shared.generated.resources.statistics_filled
import activetrack.shared.generated.resources.statistics_outlined
import org.jetbrains.compose.resources.DrawableResource

enum class BottomNav(
    val label: String,
    val selectedIcon: DrawableResource,
    val unselectedIcon: DrawableResource,
    val index: Int,
    val route: Any,
) {
    Home(
        label = "Главная",
        selectedIcon = Res.drawable.home_filled,
        unselectedIcon = Res.drawable.home_outlined,
        route = Destinations.Home,
        index = 0,
    ),
    Calendar(
        label = "Календарь",
        selectedIcon = Res.drawable.calendar_filled,
        unselectedIcon = Res.drawable.calendar_outlined,
        route = Destinations.Calendar,
        index = 1,
    ),
    Statistics(
        label = "Статистика",
        selectedIcon = Res.drawable.statistics_filled,
        unselectedIcon = Res.drawable.statistics_outlined,
        route = Destinations.Statistics,
        index = 2,
    ),
    Settings(
        label = "Настройки",
        selectedIcon = Res.drawable.settings_filled,
        unselectedIcon = Res.drawable.settings_outlined,
        route = Destinations.Settings,
        index = 3,
    ),
}

enum class NavRail(
    val label: String,
    val icon: DrawableResource,
    val selectedIcon: DrawableResource,
    val unselectedIcon: DrawableResource,
    val route: Any,
) {
    Home(
        label = "Главная",
        icon = Res.drawable.home_filled,
        selectedIcon = Res.drawable.home_filled,
        unselectedIcon = Res.drawable.home_outlined,
        route = Destinations.Home,
    ),
    Calendar(
        label = "Календарь",
        icon = Res.drawable.calendar_filled,
        selectedIcon = Res.drawable.calendar_filled,
        unselectedIcon = Res.drawable.calendar_outlined,
        route = Destinations.Calendar,
    ),
    AddTask(
        label = "Добавить задачу",
        icon = Res.drawable.add_filled,
        selectedIcon = Res.drawable.add_filled,
        unselectedIcon = Res.drawable.add_filled,
        route = Destinations.AddTask(),
    ),
    Statistics(
        label = "Статистика",
        icon = Res.drawable.statistics_filled,
        selectedIcon = Res.drawable.statistics_filled,
        unselectedIcon = Res.drawable.statistics_outlined,
        route = Destinations.Statistics,
    ),
    Settings(
        label = "Настройки",
        icon = Res.drawable.settings_filled,
        selectedIcon = Res.drawable.settings_filled,
        unselectedIcon = Res.drawable.settings_outlined,
        route = Destinations.Settings,
    ),
}
