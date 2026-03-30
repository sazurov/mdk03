package com.mdk.taskbloom.feature.addtask

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DatePickerState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimeInput
import androidx.compose.material3.TimePickerState
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion.CenterVertically
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.DialogProperties
import androidx.navigation.NavController
import com.mdk.taskbloom.core.domain.model.Task
import com.mdk.taskbloom.core.domain.model.TaskType
import com.mdk.taskbloom.core.domain.model.TextFieldState
import com.mdk.taskbloom.core.domain.model.taskTypes
import com.mdk.taskbloom.core.presentation.component.BloomButton
import com.mdk.taskbloom.core.presentation.component.BloomDateBoxField
import com.mdk.taskbloom.core.presentation.component.BloomDropDown
import com.mdk.taskbloom.core.presentation.component.BloomIncrementer
import com.mdk.taskbloom.core.presentation.component.BloomInputTextField
import com.mdk.taskbloom.core.presentation.component.BloomTopAppBar
import com.mdk.taskbloom.core.presentation.theme.SuccessColor
import com.mdk.taskbloom.core.utils.UiEvents
import com.mdk.taskbloom.core.utils.calculateFromFocusSessions
import com.mdk.taskbloom.core.utils.formattedTimeBasedOnTimeFormat
import com.mdk.taskbloom.core.utils.koinViewModel
import com.mdk.taskbloom.core.utils.selectedDateMillisToLocalDateTime
import com.mdk.taskbloom.core.utils.toLocalDateTime
import com.mdk.taskbloom.core.utils.today
import activetrack.shared.generated.resources.Res
import activetrack.shared.generated.resources.end_time
import activetrack.shared.generated.resources.ic_complete
import activetrack.shared.generated.resources.start_time
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.withContext
import kotlinx.datetime.Clock
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.LocalTime
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTaskScreen(
    navController: NavController,
    taskId: Int? = null,
    viewModel: AddTaskViewModel = koinViewModel(),
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val keyboardController = LocalSoftwareKeyboardController.current
    val sessionTime by viewModel.sessionTime.collectAsState()
    val shortBreakTime by viewModel.shortBreakTime.collectAsState()
    val longBreakTime by viewModel.longBreakTime.collectAsState()
    val hourFormat by viewModel.hourFormat.collectAsState()
    val focusSessions by viewModel.focusSessions.collectAsState()
    val showStartTimeInputDialog by viewModel.showStartTimeInputDialog.collectAsState()
    val showTaskDatePickerDialog by viewModel.showTaskDatePickerDialog.collectAsState()
    val selectedTaskType by viewModel.selectedOption.collectAsState()
    val taskName = viewModel.taskName.value
    val taskDescription = viewModel.taskDescription.value
    val taskToUpdate by viewModel.task.collectAsState()
    val taskDate by viewModel.taskDate.collectAsState()
    val startTime by viewModel.startTime.collectAsState()
    val endTime by viewModel.endTime.collectAsState()

    val startTimeState = rememberTimePickerState(
        initialHour = today().hour,
        initialMinute = today().minute,
        is24Hour = hourFormat == 24,
    )
    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = Clock.System.now().toEpochMilliseconds(),
    )

    LaunchedEffect(key1 = true) {
        viewModel.getTask(taskId)
        viewModel.setEndTime(
            calculateFromFocusSessions(
                focusSessions = focusSessions,
                sessionTime = sessionTime ?: 25,
                shortBreakTime = shortBreakTime ?: 5,
                longBreakTime = longBreakTime ?: 15,
                currentLocalDateTime = LocalDateTime(
                    year = taskDate.year,
                    month = taskDate.month,
                    dayOfMonth = taskDate.dayOfMonth,
                    hour = startTime.hour,
                    minute = startTime.minute,
                ),
            ),
        )
        withContext(Dispatchers.Main.immediate) {
            viewModel.eventsFlow.collectLatest { event ->
                when (event) {
                    is UiEvents.ShowSnackbar -> {
                        snackbarHostState.showSnackbar(
                            message = event.message,
                        )
                    }

                    UiEvents.NavigateBack -> {
                        navController.popBackStack()
                    }

                    else -> {}
                }
            }
        }
    }

    if (showStartTimeInputDialog) {
        TimerInputDialog(
            title = "Время начала",
            state = startTimeState,
            onDismiss = {
                viewModel.setShowStartTimeInputDialog(false)
            },
            onConfirmStartTime = {
                viewModel.setStartTime(it)
                viewModel.setEndTime(
                    calculateFromFocusSessions(
                        focusSessions = focusSessions,
                        sessionTime = sessionTime ?: 25,
                        shortBreakTime = shortBreakTime ?: 5,
                        longBreakTime = longBreakTime ?: 15,
                        currentLocalDateTime = LocalDateTime(
                            year = taskDate.year,
                            month = taskDate.month,
                            dayOfMonth = taskDate.dayOfMonth,
                            hour = it.hour,
                            minute = it.minute,
                        ),
                    ),
                )
                viewModel.setShowStartTimeInputDialog(false)
            },
        )
    }

    if (showTaskDatePickerDialog) {
        TaskDatePicker(
            datePickerState = datePickerState,
            dismiss = {
                viewModel.setShowTaskDatePickerDialog(false)
            },
            onConfirmDate = {
                viewModel.setTaskDate(it)
                viewModel.setShowTaskDatePickerDialog(false)
            },
        )
    }

    AddTaskScreenContent(
        snackbarHostState = snackbarHostState,
        hourFormat = hourFormat ?: 24,
        taskOptions = taskTypes,
        selectedTaskType = selectedTaskType,
        taskName = taskName,
        taskDescription = taskDescription,
        taskDate = taskDate,
        startTime = startTime,
        endTime = endTime,
        focusSessions = focusSessions,
        onTaskNameChange = {
            viewModel.setTaskName(it)
        },
        onIncrementFocusSessions = {
            viewModel.incrementFocusSessions()
        },
        onDecrementIncrementFocusSessions = {
            viewModel.decrementFocusSessions()
        },
        onSelectedTaskTypeChange = {
            viewModel.setSelectedOption(it)
        },
        onTaskDescriptionChange = {
            viewModel.setTaskDescription(it)
        },
        onClickPickStartTime = {
            viewModel.setShowStartTimeInputDialog(true)
        },
        onClickPickDate = {
            viewModel.setShowTaskDatePickerDialog(true)
        },
        onClickAddTask = {
            keyboardController?.hide()
            if (taskToUpdate != null) {
                viewModel.updateTask(
                    task = Task(
                        id = taskToUpdate!!.id,
                        name = taskName,
                        description = taskDescription,
                        start = toLocalDateTime(
                            date = taskDate.date,
                            hour = startTime.hour,
                            minute = startTime.minute,
                        ),
                        color = selectedTaskType.color,
                        current = "Focus",
                        date = taskDate,
                        focusSessions = focusSessions,
                        completed = false,
                        type = selectedTaskType.name,
                        consumedFocusTime = 0L,
                        consumedShortBreakTime = 0L,
                        consumedLongBreakTime = 0L,
                        inProgressTask = false,
                        currentCycle = 0,
                        active = false,
                    ),
                )
            } else {
                viewModel.addTask(
                    task = Task(
                        id = 0,
                        name = taskName,
                        description = taskDescription,
                        start = toLocalDateTime(
                            date = taskDate.date,
                            hour = startTime.hour,
                            minute = startTime.minute,
                        ),
                        color = selectedTaskType.color,
                        current = "Focus",
                        date = taskDate,
                        focusSessions = focusSessions,
                        completed = false,
                        type = selectedTaskType.name,
                        consumedFocusTime = 0L,
                        consumedShortBreakTime = 0L,
                        consumedLongBreakTime = 0L,
                        inProgressTask = false,
                        currentCycle = 0,
                        active = false,
                    ),
                )
            }
        },
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AddTaskScreenContent(
    snackbarHostState: SnackbarHostState,
    hourFormat: Int,
    taskOptions: List<TaskType>,
    selectedTaskType: TaskType,
    onSelectedTaskTypeChange: (TaskType) -> Unit,
    taskName: String,
    taskDescription: String,
    onTaskDescriptionChange: (String) -> Unit,
    focusSessions: Int,
    onTaskNameChange: (String) -> Unit,
    onIncrementFocusSessions: () -> Unit,
    onDecrementIncrementFocusSessions: () -> Unit,
    onClickAddTask: () -> Unit,
    onClickPickStartTime: () -> Unit,
    onClickPickDate: () -> Unit,
    taskDate: LocalDateTime,
    startTime: LocalTime,
    endTime: LocalTime,
) {
    Scaffold(
        snackbarHost = {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.TopCenter, // Change to your desired position
            ) {
                SnackbarHost(
                    hostState = snackbarHostState,
                    snackbar = {
                        Card(
                            modifier = Modifier
                                .padding(horizontal = 16.dp)
                                .clickable {
                                    snackbarHostState.currentSnackbarData?.dismiss()
                                },
                            border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.secondary,
                            ),
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalAlignment = CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                            ) {
                                Text(
                                    modifier = Modifier
                                        .fillMaxWidth(.85f),
                                    text = it.visuals.message,
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        color = MaterialTheme.colorScheme.onPrimary,
                                    ),
                                )
                                Image(
                                    modifier = Modifier
                                        .size(32.dp),
                                    painter = painterResource(
                                        Res.drawable.ic_complete
                                    ),
                                    contentDescription = "Параметры задачи",
                                )
                            }
                        }
                    },
                )
            }
        },
        topBar = {
            BloomTopAppBar {
                Text(text = "Добавить задачу")
            }
        },
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier.padding(paddingValues),
            contentPadding = PaddingValues(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            item {
                BloomInputTextField(
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 3,
                    label = {
                        Text(
                            text = "Название задачи",
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 16.sp,
                            ),
                        )
                    },
                    value = TextFieldState(text = taskName),
                    onValueChange = onTaskNameChange,
                    placeholder = {
                        Text(
                            text = "Введите название задачи",
                            style = MaterialTheme.typography.titleSmall,
                        )
                    },
                    keyboardOptions = KeyboardOptions.Default.copy(
                        capitalization = KeyboardCapitalization.Words,
                    ),
                    textStyle = MaterialTheme.typography.titleSmall.copy(
                        fontSize = 16.sp,
                    ),
                )
            }
            item {
                BloomInputTextField(
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 5,
                    label = {
                        Text(
                            text = "Описание",
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 16.sp,
                            ),
                        )
                    },
                    value = TextFieldState(text = taskDescription),
                    onValueChange = onTaskDescriptionChange,
                    placeholder = {
                        Text(
                            text = "Введите описание",
                            style = MaterialTheme.typography.titleSmall,
                        )
                    },
                    keyboardOptions = KeyboardOptions.Default.copy(
                        capitalization = KeyboardCapitalization.Sentences,
                    ),
                    textStyle = MaterialTheme.typography.titleSmall.copy(
                        fontSize = 16.sp,
                    ),
                )
            }
            item {
                BloomDateBoxField(
                    modifier = Modifier
                        .fillMaxWidth(),
                    label = {
                        Text(
                            text = "Дата",
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 16.sp,
                            ),
                        )
                    },
                    currentTextState = TextFieldState(
                        text = taskDate.date.toString(),
                    ),
                    onClick = onClickPickDate,
                    textStyle = MaterialTheme.typography.titleSmall.copy(
                        fontSize = 16.sp,
                    ),
                )
            }

            item {
                BloomDropDown(
                    label = {
                        Text(
                            text = "Тип задачи",
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 16.sp,
                            ),
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                    options = taskOptions,
                    selectedOption = TextFieldState(selectedTaskType.name),
                    onOptionSelected = onSelectedTaskTypeChange,
                    textStyle = MaterialTheme.typography.titleSmall.copy(
                        fontSize = 16.sp,
                    ),
                )
            }

            item {
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    TimeComponent(
                        time = startTime,
                        hourFormat = hourFormat,
                        title = "Время начала",
                        icon = Res.drawable.start_time,
                        iconColor = MaterialTheme.colorScheme.primary,
                        iconSize = 24,
                        onClick = onClickPickStartTime,
                    )

                    DashedDivider(
                        color = MaterialTheme.colorScheme.primary,
                        thickness = 3.dp,
                        phase = 5f,
                        modifier = Modifier
                            .width(180.dp),
                    )

                    TimeComponent(
                        time = endTime,
                        hourFormat = hourFormat,
                        title = "Время окончания",
                        icon = Res.drawable.end_time,
                        iconColor = SuccessColor,
                        onClick = {},
                    )
                }
            }

            item {
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    text = "Количество фокусов",
                    style = MaterialTheme.typography.titleMedium.copy(
                        textAlign = TextAlign.Center,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 18.sp,
                    ),
                )
            }

            item {
                BloomIncrementer(
                    modifier = Modifier.fillMaxWidth(),
                    onClickRemove = {
                        onDecrementIncrementFocusSessions()
                    },
                    onClickAdd = {
                        onIncrementFocusSessions()
                    },
                    currentValue = focusSessions,
                )
            }

            item {
                Spacer(modifier = Modifier.height(12.dp))
            }

            item {
                BloomButton(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    onClick = onClickAddTask,
                    content = {
                        Text(text = "Сохранить")
                    },
                )
            }
        }
    }
}

@Composable
private fun TimeComponent(
    title: String,
    icon: DrawableResource,
    iconColor: Color,
    iconSize: Int = 32,
    time: LocalTime,
    hourFormat: Int,
    onClick: () -> Unit,
) {
    Column(
        modifier = Modifier.clickable {
            onClick()
        },
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp,
            ),
        )
        Row(
            modifier = Modifier,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = CenterVertically,
        ) {
            Text(
                text = time.formattedTimeBasedOnTimeFormat(hourFormat),
                style = MaterialTheme.typography.titleSmall.copy(
                    fontSize = 16.sp,
                ),
            )

            Icon(
                modifier = Modifier
                    .size(iconSize.dp),
                painter = painterResource(icon),
                contentDescription = title,
                tint = iconColor,
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimerInputDialog(
    title: String,
    modifier: Modifier = Modifier,
    onDismiss: () -> Unit,
    state: TimePickerState,
    onConfirmStartTime: (LocalTime) -> Unit,
) {
    AlertDialog(
        properties = DialogProperties(usePlatformDefaultWidth = true),
        modifier = modifier,
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
            )
        },
        text = {
            TimeInput(
                modifier = Modifier.fillMaxWidth(),
                state = state,
            )
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss,
                content = {
                    Text(text = "Отмена")
                },
            )
        },
        confirmButton = {
            TextButton(
                onClick = {
                    onConfirmStartTime(
                        LocalTime(
                            hour = state.hour,
                            minute = state.minute,
                        ),
                    )
                    onDismiss()
                },
                content = {
                    Text(text = "ОК")
                },
            )
        },
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskDatePicker(
    datePickerState: DatePickerState,
    dismiss: () -> Unit,
    onConfirmDate: (LocalDateTime) -> Unit,
) {
    DatePickerDialog(
        onDismissRequest = { dismiss() },
        dismissButton = {
            TextButton(onClick = dismiss) {
                Text(text = "Отмена")
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    onConfirmDate(datePickerState.selectedDateMillis.selectedDateMillisToLocalDateTime())
                    dismiss()
                },
            ) {
                Text(text = "ОК")
            }
        },
    ) {
        DatePicker(state = datePickerState)
    }
}

@Composable
fun DashedDivider(
    thickness: Dp,
    color: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    phase: Float = 10f,
    intervals: FloatArray = floatArrayOf(10f, 10f),
    modifier: Modifier,
) {
    Canvas(
        modifier = modifier,
    ) {
        val dividerHeight = thickness.toPx()
        drawRoundRect(
            color = color,
            style = Stroke(
                width = dividerHeight,
                pathEffect = PathEffect.dashPathEffect(
                    intervals = intervals,
                    phase = phase,
                ),
            ),
        )
    }
}
