
package com.mdk.taskbloom.feature.statistics

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mdk.taskbloom.core.domain.model.Task
import com.mdk.taskbloom.core.domain.repository.settings.SettingsRepository
import com.mdk.taskbloom.core.domain.repository.tasks.TasksRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class StatisticsViewModel(
    private val tasksRepository: TasksRepository,
    settingsRepository: SettingsRepository,
) : ViewModel() {
    val hourFormat = settingsRepository.getHourFormat()
        .map {
            it
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = null,
        )

    val sessionTime = settingsRepository.getSessionTime()
        .map {
            it
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = null,
        )
    val shortBreakTime = settingsRepository.getShortBreakTime()
        .map { it }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = null,
        )
    val longBreakTime = settingsRepository.getLongBreakTime()
        .map { it }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = null,
        )

    val tasks = tasksRepository.getTasks()
        .map { tasks ->
            tasks.sortedByDescending { it.date }
                .filter {
                    it.completed
                }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList(),
        )

    fun deleteTask(task: Task) {
        viewModelScope.launch {
            tasksRepository.deleteTask(task.id)
        }
    }

    val openedTasks = mutableStateListOf<Task?>(null)
    fun openTaskOptions(task: Task?) {
        if (openedTasks.contains(task)) {
            openedTasks.remove(task)
        } else {
            openedTasks.add(task)
        }
    }
}
