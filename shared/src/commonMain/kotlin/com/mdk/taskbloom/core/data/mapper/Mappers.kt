
package com.mdk.taskbloom.core.data.mapper

import com.mdk.taskbloom.core.domain.model.Task
import com.mdk.taskbloom.core.utils.dateTimeToString
import database.TaskEntity
import kotlinx.datetime.toLocalDateTime

fun TaskEntity.toTask() = Task(
    id = id,
    name = name,
    description = description,
    type = type,
    start = start.toLocalDateTime(),
    color = color,
    current = current,
    date = date.toLocalDateTime(),
    focusSessions = focusSessions,
    completed = completed,
    consumedFocusTime = consumedFocusTime,
    consumedShortBreakTime = consumedShortBreakTime,
    consumedLongBreakTime = consumedLongBreakTime,
    inProgressTask = inProgressTask,
    currentCycle = currentCycle,
    active = active,
)

fun Task.toTaskEntity() = TaskEntity(
    id = id,
    name = name,
    description = description,
    type = type,
    start = start.dateTimeToString(),
    color = color,
    current = current,
    date = date.dateTimeToString(),
    focusSessions = focusSessions,
    completed = completed,
    consumedFocusTime = consumedFocusTime,
    consumedShortBreakTime = consumedShortBreakTime,
    consumedLongBreakTime = consumedLongBreakTime,
    inProgressTask = inProgressTask,
    currentCycle = currentCycle,
    active = active,
)
