package com.mdk.taskbloom.core.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.mdk.taskbloom.feature.addtask.AddTaskScreen
import com.mdk.taskbloom.feature.calendar.CalendarScreen
import com.mdk.taskbloom.feature.home.AllTasksScreen
import com.mdk.taskbloom.feature.home.HomeScreen
import com.mdk.taskbloom.feature.onboarding.OnboardingScreen
import com.mdk.taskbloom.feature.onboarding.UsernameScreen
import com.mdk.taskbloom.feature.settings.SettingsScreen
import com.mdk.taskbloom.feature.statistics.AllStatisticsScreen
import com.mdk.taskbloom.feature.statistics.StatisticsScreen
import com.mdk.taskbloom.feature.taskprogress.TaskProgressScreen

@Composable
fun AppNavHost(
    completedOnboarding: Boolean,
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        modifier = modifier,
        navController = navController,
         startDestination = if (completedOnboarding) Destinations.Home else Destinations.Onboarding
    ) {
        composable<Destinations.Onboarding> {
            OnboardingScreen(
                navController = navController
            )
        }

        composable<Destinations.Username> {
            UsernameScreen(
                navController = navController
            )
        }

        composable<Destinations.Home> {
            HomeScreen(
                navController = navController
            )
        }

        composable<Destinations.AllTasks> { backStackEntry ->
            val allTasks: Destinations.AllTasks = backStackEntry.toRoute()
             AllTasksScreen(
                 type = allTasks.type,
                 navController = navController
             )
        }

        composable<Destinations.AddTask> { backStackEntry ->
            val addTask: Destinations.AddTask = backStackEntry.toRoute()
            AddTaskScreen(
                taskId = addTask.taskId,
                navController = navController
            )
        }

        composable<Destinations.Calendar> {
            CalendarScreen(navController = navController)
        }

        composable<Destinations.Statistics> {
            StatisticsScreen(navController = navController)
        }

        composable<Destinations.AllStatistics> {
            AllStatisticsScreen(navController = navController)
        }

        composable<Destinations.Settings> {
            SettingsScreen(navController = navController)
        }

        composable<Destinations.TaskProgress> { backStackEntry ->
            val taskProgress: Destinations.TaskProgress = backStackEntry.toRoute()
            TaskProgressScreen(
                taskId = taskProgress.taskId,
                navController = navController
            )
        }
    }
}
