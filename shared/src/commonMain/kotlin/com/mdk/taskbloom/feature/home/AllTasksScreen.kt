package com.mdk.taskbloom.feature.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.mdk.taskbloom.core.domain.model.Task
import com.mdk.taskbloom.core.presentation.component.BloomTopAppBar
import com.mdk.taskbloom.core.presentation.component.TaskCard
import com.mdk.taskbloom.core.presentation.navigation.Destinations
import com.mdk.taskbloom.core.utils.koinViewModel
import com.mdk.taskbloom.feature.home.component.TaskOptionsBottomSheet

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AllTasksScreen(
    type: String,
    navController: NavController,
    viewModel:HomeViewModel =  koinViewModel()
) {
    /*StatusBarColors(
        statusBarColor = MaterialTheme.colorScheme.background,
        navBarColor = MaterialTheme.colorScheme.background,
    )*/
    val tasksState = viewModel.tasks.collectAsState().value
    val hourFormat = viewModel.hourFormat.collectAsState().value
    val sessionTime = viewModel.sessionTime.collectAsState().value ?: 25
    val shortBreakTime = viewModel.shortBreakTime.collectAsState().value ?: 5
    val longBreakTime = viewModel.longBreakTime.collectAsState().value ?: 15
    val selectedTask = viewModel.selectedTask.collectAsState().value
    val openBottomSheet = viewModel.openBottomSheet.collectAsState().value
    val bottomSheetState = rememberModalBottomSheetState()

    if (openBottomSheet) {
        if (selectedTask != null) {
            TaskOptionsBottomSheet(
                type = type,
                bottomSheetState = bottomSheetState,
                onClickCancel = {
                    viewModel.openBottomSheet(false)
                },
                onClickDelete = {
                    viewModel.deleteTask(it)
                },
                onDismissRequest = {
                    viewModel.openBottomSheet(false)
                    viewModel.selectTask(null)
                },
                onClickPushToTomorrow = {
                    viewModel.pushToTomorrow(it)
                },
                onClickPushToToday = {
                    viewModel.pushToToday(it)
                },
                onClickMarkAsCompleted = {
                    viewModel.markAsCompleted(it)
                },
                onClickEditTask = {
                    navController.navigate(Destinations.AddTask(taskId = it.id))
                },
                task = selectedTask,
            )
        }
    }

    AllTasksScreenContent(
        type = type,
        tasksState = tasksState,
        timeFormat = hourFormat,
        sessionTime = sessionTime,
        shortBreakTime = shortBreakTime,
        longBreakTime = longBreakTime,
        onClickNavigateBack = {
            navController.popBackStack()
        },
        onClickTaskOptions = {
            viewModel.selectTask(it)
            viewModel.openBottomSheet(true)
        },
        onClickTask = {
            navController.navigate(Destinations.TaskProgress(taskId = it.id))
        },
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AllTasksScreenContent(
    tasksState: TasksState,
    timeFormat: Int,
    sessionTime: Int,
    shortBreakTime: Int,
    longBreakTime: Int,
    onClickNavigateBack: () -> Unit,
    onClickTaskOptions: (task: Task) -> Unit,
    onClickTask: (task: Task) -> Unit,
    type: String,
) {
    Box(
        modifier = Modifier.fillMaxSize(),
    ) {
        when (tasksState) {
            is TasksState.Loading -> {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center),
                )
            }

            is TasksState.Success -> {
                val tasks = tasksState.tasks
                val overdueTasks = tasksState.overdueTasks
                Scaffold(
                    topBar = {
                        BloomTopAppBar(
                            hasBackNavigation = true,
                            navigationIcon = {
                                IconButton(onClick = onClickNavigateBack) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                                        contentDescription = "Назад",
                                    )
                                }
                            },
                        ) {
                            Text(
                                text = "${
                                if (type == "today") "Задачи на сегодня" else "Просроченные задачи"
                                } (${
                                    if (type == "today") tasks.size else overdueTasks.size
                                })",
                                color = if (type == "today") MaterialTheme.colorScheme.onBackground else MaterialTheme.colorScheme.error,
                            )
                        }
                    },
                ) { paddingValues ->
                    LazyColumn(
                        modifier = Modifier
                            .padding(paddingValues)
                            .fillMaxSize(),
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        items(
                            items = if (type == "today") tasks else overdueTasks,
                            key = { it.id },
                        ) {
                            TaskCard(
                                type = type,
                                task = it,
                                hourFormat = timeFormat,
                                onClick = onClickTask,
                                onShowTaskOption = onClickTaskOptions,
                                focusSessions = it.focusSessions,
                                sessionTime = sessionTime,
                                shortBreakTime = shortBreakTime,
                                longBreakTime = longBreakTime,
                            )
                        }
                    }
                }
            }
        }
    }
}
