
package com.mdk.taskbloom.core.domain.model

import activetrack.shared.generated.resources.Res
import activetrack.shared.generated.resources.other
import activetrack.shared.generated.resources.personal
import activetrack.shared.generated.resources.study
import activetrack.shared.generated.resources.work
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.ExperimentalResourceApi

data class TaskType @OptIn(ExperimentalResourceApi::class) constructor(
    val name: String,
    val icon: DrawableResource,
    val color: Long,
) {
    override fun toString(): String {
        return name
    }
}

@OptIn(ExperimentalResourceApi::class)
val taskTypes = listOf(
    TaskType(
        name = "Work",
        icon = Res.drawable.work,
        color = 0xFF3375fd,
    ),
    TaskType(
        name = "Study",
        icon = Res.drawable.study,
        color = 0xFFff686d,
    ),
    TaskType(
        name = "Personal",
        icon = Res.drawable.personal,
        color = 0xFF24c469,
    ),
    TaskType(
        name = "Other skibidi",
        icon = Res.drawable.other,
        color = 0xFF734efe,
    ),
)
