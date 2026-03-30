
package com.mdk.taskbloom.feature.home.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Done
import androidx.compose.material.icons.outlined.EditCalendar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mdk.taskbloom.core.domain.model.Task

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskOptionsBottomSheet(
    bottomSheetState: SheetState,
    onClickCancel: (task: Task) -> Unit,
    onClickDelete: (task: Task) -> Unit,
    onClickPushToTomorrow: (task: Task) -> Unit,
    task: Task,
    onDismissRequest: () -> Unit,
    onClickMarkAsCompleted: (task: Task) -> Unit,
    onClickEditTask: (task: Task) -> Unit,
    type: String,
    onClickPushToToday: (task: Task) -> Unit,
) {
    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        sheetState = bottomSheetState,
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(24.dp),
        ) {
            Option(
                icon = Icons.Default.Edit,
                text = "Редактировать задачу",
                onClick = {
                    onClickEditTask(task)
                    onDismissRequest()
                },
            )
            Option(
                icon = Icons.Outlined.EditCalendar,
                text = if (type == "overdue") "Перенести на сегодня" else "Перенести на завтра",
                onClick = {
                    if (type == "overdue") onClickPushToToday(task) else onClickPushToTomorrow(task)
                    onDismissRequest()
                },
            )
            Option(
                icon = Icons.Outlined.Done,
                text = "Отметить как выполненную",
                onClick = {
                    onClickMarkAsCompleted(task)
                    onDismissRequest()
                },
            )
            Option(
                icon = Icons.Outlined.Delete,
                text = "Удалить задачу",
                onClick = {
                    onClickDelete(task)
                    onDismissRequest()
                },
            )
            Option(
                icon = Icons.Outlined.Close,
                text = "Отмена",
                onClick = {
                    onClickCancel(task)
                    onDismissRequest()
                },
            )
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}
