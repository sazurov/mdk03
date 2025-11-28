package com.mdk.taskbloom

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.mdk.taskbloom.core.presentation.theme.TaskBloomTheme
import com.mdk.taskbloom.core.utils.koinViewModel
import com.mdk.taskbloom.main.MainScreen
import com.mdk.taskbloom.main.MainViewModel
import com.mdk.taskbloom.main.OnBoardingState

@Composable
fun TaskBloomApp(
    mainViewModel: MainViewModel = koinViewModel(),
) {
    val darkTheme = when (mainViewModel.appTheme.collectAsState().value) {
        1 -> true
        else -> false
    }
    val onBoardingCompleted = mainViewModel.onBoardingCompleted.collectAsState().value

    TaskBloomTheme(
        useDarkTheme = darkTheme,
    ) {
        val navController = rememberNavController()

        when (onBoardingCompleted) {
            is OnBoardingState.Success -> {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    MainScreen(
                        onBoardingCompleted = onBoardingCompleted.completed,
                        navController = navController,
                    )
                }
            }

            else -> {}
        }
    }
}
