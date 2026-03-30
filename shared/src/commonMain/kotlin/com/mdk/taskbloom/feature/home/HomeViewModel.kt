
package com.mdk.taskbloom.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mdk.taskbloom.core.domain.model.Task
import com.mdk.taskbloom.core.domain.repository.settings.SettingsRepository
import com.mdk.taskbloom.core.domain.repository.tasks.TasksRepository
import com.mdk.taskbloom.core.utils.plusDays
import com.mdk.taskbloom.core.utils.today
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.datetime.Clock
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime

class HomeViewModel(
    private val tasksRepository: TasksRepository,
    private val settingsRepository: SettingsRepository,
) : ViewModel() {
    private val _openBottomSheet = MutableStateFlow(false)
    val openBottomSheet = _openBottomSheet.asStateFlow()
    fun openBottomSheet(value: Boolean) {
        _openBottomSheet.value = value
    }

    val hourFormat = settingsRepository.getHourFormat()
        .map { it ?: 24 }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = 24,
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

    val remindersOn = settingsRepository.remindersOn()
        .map {
            ReminderState.Success(it)
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = ReminderState.Loading,
        )

    fun deleteTask(task: Task) {
        viewModelScope.launch {
            tasksRepository.deleteTask(task.id)
        }
    }

    private val _selectedTask = MutableStateFlow<Task?>(null)
    val selectedTask = _selectedTask.asStateFlow()
    fun selectTask(task: Task?) {
        _selectedTask.value = task
    }

    fun pushToTomorrow(task: Task) {
        viewModelScope.launch {
            tasksRepository.updateTask(
                task.copy(
                    date = task.date.plusDays(1),
                    start = task.start.plusDays(1),
                ),
            )
        }
    }

    fun pushToToday(task: Task) {
        viewModelScope.launch {
            tasksRepository.updateTask(
                task.copy(
                    date = today(),
                    start = today(),
                ),
            )
        }
    }

    fun markAsCompleted(task: Task) {
        viewModelScope.launch {
            tasksRepository.updateTaskCompleted(
                id = task.id,
                completed = true,
            )
            tasksRepository.updateTaskActive(
                id = task.id,
                active = false,
            )
            tasksRepository.updateTaskInProgress(
                id = task.id,
                inProgressTask = false,
            )
        }
    }

    val tasks = tasksRepository.getTasks()
        .map { tasks ->
            TasksState.Success(
                tasks = tasks
                    .sortedBy { it.start }
                    .filter {
                        it.date.date == Clock.System.now()
                            .toLocalDateTime(TimeZone.currentSystemDefault()).date
                    },
                overdueTasks = tasks
                    .sortedBy { it.start }
                    .filter {
                        it.date.date < Clock.System.now()
                            .toLocalDateTime(TimeZone.currentSystemDefault()).date &&
                            !it.completed
                    },
            )
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = TasksState.Loading,
        )

    val username = settingsRepository.getUsername()
        .map { it }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = null,
        )

    val shortBreakColor = settingsRepository.shortBreakColor()
        .map { it }
        .stateIn(
            viewModelScope,
            started = SharingStarted.WhileSubscribed(),
            initialValue = null,
        )

    val longBreakColor = settingsRepository.longBreakColor()
        .map { it }
        .stateIn(
            viewModelScope,
            started = SharingStarted.WhileSubscribed(),
            initialValue = null,
        )

    val focusColor = settingsRepository.focusColor()
        .map { it }
        .stateIn(
            viewModelScope,
            started = SharingStarted.WhileSubscribed(),
            initialValue = null,
        )

    fun toggleReminder(value: Int) {
        viewModelScope.launch {
            settingsRepository.toggleReminder(value)
        }
    }
}

sealed class TasksState {
    data object Loading : TasksState()
    data class Success(
        val tasks: List<Task>,
        val overdueTasks: List<Task>,
    ) : TasksState()
}

sealed class ReminderState {
    data object Loading : ReminderState()
    data class Success(val reminderOn: Int?) : ReminderState()
}
