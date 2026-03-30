
package com.mdk.taskbloom.feature.settings

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.VolumeUp
import androidx.compose.material.icons.outlined.HourglassEmpty
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.KeyboardArrowUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.mdk.taskbloom.core.domain.model.TextFieldState
import com.mdk.taskbloom.core.presentation.component.BloomDropDown
import com.mdk.taskbloom.core.presentation.component.BloomInputTextField
import com.mdk.taskbloom.core.presentation.component.BloomTopAppBar
import com.mdk.taskbloom.core.presentation.theme.Blue
import com.mdk.taskbloom.core.presentation.theme.Green
import com.mdk.taskbloom.core.presentation.theme.LightBlue
import com.mdk.taskbloom.core.presentation.theme.LightGreen
import com.mdk.taskbloom.core.presentation.theme.LongBreakColor
import com.mdk.taskbloom.core.presentation.theme.Orange
import com.mdk.taskbloom.core.presentation.theme.Pink
import com.mdk.taskbloom.core.presentation.theme.Red
import com.mdk.taskbloom.core.presentation.theme.SessionColor
import com.mdk.taskbloom.core.presentation.theme.ShortBreakColor
import com.mdk.taskbloom.core.presentation.theme.Yellow
import com.mdk.taskbloom.core.utils.isDigitsOnly
import com.mdk.taskbloom.core.utils.koinViewModel
import com.mdk.taskbloom.core.utils.timeFormat

@Composable
fun SettingsScreen(
    navController: NavController,
    viewModel: SettingsViewModel = koinViewModel(),
) {
    val darkTheme = when (viewModel.appTheme.collectAsState().value) {
        1 -> true
        else -> false
    }
    /*StatusBarColors(
        statusBarColor = MaterialTheme.colorScheme.background,
        navBarColor = MaterialTheme.colorScheme.background,
    )*/

    val sessionTime = viewModel.sessionTime.collectAsState().value ?: 25
    val shortBreakTime = viewModel.shortBreakTime.collectAsState().value ?: 5
    val longBreakTime = viewModel.longBreakTime.collectAsState().value ?: 15
    val timeFormat = viewModel.timeFormat.collectAsState().value ?: 24
    val selectedColorCardTitle = viewModel.selectedColorCardTitle.collectAsState().value
    val currentShortBreakColor = viewModel.shortBreakColor.collectAsState().value
    val currentLongBreakColor = viewModel.longBreakColor.collectAsState().value
    val currentSessionColor = viewModel.focusColor.collectAsState().value
    val showColorDialog = viewModel.showColorDialog.collectAsState().value

    SettingsScreenContent(
        darkTheme = darkTheme,
        onDarkThemeChange = { themeValue ->
            viewModel.setAppTheme(if (themeValue) 1 else 0)
        },
        optionsOpened = viewModel.optionsOpened,
        openOptions = { option ->
            viewModel.openOptions(option)
        },
        focusSessionMinutes = sessionTime,
        onFocusSessionMinutesChange = { time ->
            if (time.isEmpty()) {
                viewModel.setSessionTime(0)
                return@SettingsScreenContent
            }
            if (time.isDigitsOnly().not()) {
                return@SettingsScreenContent
            }
            viewModel.setSessionTime(time.toInt())
        },
        shortBreakMinutes = shortBreakTime,
        onShortBreakMinutesChange = { time ->
            if (time.isEmpty()) {
                viewModel.setShortBreakTime(0)
                return@SettingsScreenContent
            }
            if (time.isDigitsOnly().not()) {
                return@SettingsScreenContent
            }
            viewModel.setShortBreakTime(time.toInt())
        },
        longBreakMinutes = longBreakTime,
        onLongBreakMinutesChange = { time ->
            if (time.isEmpty()) {
                viewModel.setLongBreakTime(0)
                return@SettingsScreenContent
            }
            if (time.isDigitsOnly().not()) {
                return@SettingsScreenContent
            }
            viewModel.setLongBreakTime(time.toInt())
        },
        hourFormats = viewModel.hourFormats,
        selectedHourFormat = timeFormat,
        onHourFormatChange = {
            viewModel.setHourFormat(it)
        },
        showColorDialog = showColorDialog,
        selectedColorCardTitle = selectedColorCardTitle,
        onColorCardTitleChange = {
            viewModel.setSelectedColorCardTitle(it)
        },
        onShowColorDialog = {
            viewModel.setShowColorDialog(it)
        },
        currentShortBreakColor = if (currentShortBreakColor?.toInt() == 0 || currentShortBreakColor == null) {
            ShortBreakColor
        } else {
            currentShortBreakColor
        },
        currentLongBreakColor = if (currentLongBreakColor?.toInt() == 0 || currentLongBreakColor == null) {
            LongBreakColor
        } else {
            currentLongBreakColor
        },
        currentSessionColor = if (currentSessionColor?.toInt() == 0 || currentSessionColor == null) {
            SessionColor
        } else {
            currentSessionColor
        },
        onSelectColor = {
            when (selectedColorCardTitle) {
                "Сессия фокуса" -> {
                    viewModel.setFocusColor(it)
                }

                "Короткий перерыв" -> {
                    viewModel.setShortBreakColor(it)
                }

                "Длинный перерыв" -> {
                    viewModel.setLongBreakColor(it)
                }
            }
        },
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreenContent(
    optionsOpened: List<String>,
    openOptions: (String) -> Unit,
    focusSessionMinutes: Int,
    onFocusSessionMinutesChange: (String) -> Unit,
    shortBreakMinutes: Int,
    onShortBreakMinutesChange: (String) -> Unit,
    longBreakMinutes: Int,
    onLongBreakMinutesChange: (String) -> Unit,
    hourFormats: List<String>,
    selectedHourFormat: Int,
    onHourFormatChange: (Int) -> Unit,
    showColorDialog: Boolean,
    selectedColorCardTitle: String,
    onColorCardTitleChange: (String) -> Unit,
    onShowColorDialog: (Boolean) -> Unit,
    darkTheme: Boolean,
    onDarkThemeChange: (Boolean) -> Unit,
    currentShortBreakColor: Long,
    currentLongBreakColor: Long,
    currentSessionColor: Long,
    onSelectColor: (Long) -> Unit,
) {
    Scaffold(
        topBar = {
            BloomTopAppBar(
                hasBackNavigation = false,
            ) {
                Text(text = "Настройки")
            }
        },
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            item {
                FocusSessionsSetting(
                    focusSessionMinutes = focusSessionMinutes,
                    onFocusSessionMinutesChange = onFocusSessionMinutesChange,
                    shortBreakMinutes = shortBreakMinutes,
                    onShortBreakMinutesChange = onShortBreakMinutesChange,
                    longBreakMinutes = longBreakMinutes,
                    onLongBreakMinutesChange = onLongBreakMinutesChange,
                    expanded = { title ->
                        optionsOpened.contains(title)
                    },
                    onExpand = { title ->
                        openOptions(title)
                    },
                )
            }
            item {
                TimeSetting(
                    expanded = { title ->
                        optionsOpened.contains(title)
                    },
                    onExpand = { title ->
                        openOptions(title)
                    },
                    hourFormats = hourFormats,
                    selectedHourFormat = selectedHourFormat,
                    onHourFormatChange = onHourFormatChange,
                )
            }
            /*item {
                SoundSetting(
                    expanded = { title ->
                        optionsOpened.contains(title)
                    },
                    onExpand = { title ->
                        openOptions(title)
                    }
                )
            }*/
            item {
                ThemeSetting(
                    expanded = { title ->
                        optionsOpened.contains(title)
                    },
                    onExpand = { title ->
                        openOptions(title)
                    },
                    showColorDialog = showColorDialog,
                    selectedColorCardTitle = selectedColorCardTitle,
                    onColorCardTitleChange = onColorCardTitleChange,
                    onShowColorDialog = onShowColorDialog,
                    darkTheme = darkTheme,
                    onDarkThemeChange = onDarkThemeChange,
                    currentShortBreakColor = currentShortBreakColor,
                    currentLongBreakColor = currentLongBreakColor,
                    currentSessionColor = currentSessionColor,
                    onSelectColor = onSelectColor,
                )
            }
        }
    }
}

@Composable
fun FocusSessionsSetting(
    focusSessionMinutes: Int,
    onFocusSessionMinutesChange: (String) -> Unit,
    shortBreakMinutes: Int,
    onShortBreakMinutesChange: (String) -> Unit,
    longBreakMinutes: Int,
    onLongBreakMinutesChange: (String) -> Unit,
    onExpand: (String) -> Unit,
    expanded: (String) -> Boolean,
) {
    SettingCard(
        onExpand = {
            onExpand("Сессии фокуса")
        },
        expanded = expanded("Сессии фокуса"),
        title = "Сессии фокуса",
        icon = Icons.Outlined.HourglassEmpty,
        content = {
            var autoStartBreaks by remember { mutableStateOf(false) }
            var autoStartFocusSession by remember { mutableStateOf(false) }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                SessionTime(
                    modifier = Modifier.weight(1f),
                    title = "Сессия",
                    currentValue = focusSessionMinutes.toString(),
                    onValueChange = {
                        onFocusSessionMinutesChange(it)
                    },
                )
                SessionTime(
                    modifier = Modifier.weight(1f),
                    title = "Короткий перерыв",
                    currentValue = shortBreakMinutes.toString(),
                    onValueChange = {
                        onShortBreakMinutesChange(it)
                    },
                )
                SessionTime(
                    modifier = Modifier.weight(1f),
                    title = "Длинный перерыв",
                    currentValue = longBreakMinutes.toString(),
                    onValueChange = {
                        onLongBreakMinutesChange(it)
                    },
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            AutoStartSession(
                title = "Автозапуск перерывов",
                checked = autoStartBreaks,
                onCheckedChange = {
                    autoStartBreaks = it
                },
            )
            Spacer(modifier = Modifier.height(12.dp))
            AutoStartSession(
                title = "Автозапуск сессий",
                checked = autoStartFocusSession,
                onCheckedChange = {
                    autoStartFocusSession = it
                },
            )
        },
    )
}

@Composable
fun TimeSetting(
    onExpand: (String) -> Unit,
    expanded: (String) -> Boolean,
    hourFormats: List<String>,
    selectedHourFormat: Int,
    onHourFormatChange: (Int) -> Unit,
) {
    SettingCard(
        onExpand = {
            onExpand("Время")
        },
        expanded = expanded("Время"),
        title = "Время",
        icon = Icons.Outlined.Timer,
        content = {
            SoundSelection(
                title = "Формат времени",
                options = hourFormats,
                selectedOption = selectedHourFormat.timeFormat(),
                onSelectOption = {
                    onHourFormatChange(it.timeFormat())
                    onExpand("Время")
                },
            )
        },
    )
}

@Composable
fun ThemeSetting(
    onExpand: (String) -> Unit,
    expanded: (String) -> Boolean,
    showColorDialog: Boolean,
    selectedColorCardTitle: String,
    onColorCardTitleChange: (String) -> Unit,
    onShowColorDialog: (Boolean) -> Unit,
    darkTheme: Boolean,
    onDarkThemeChange: (Boolean) -> Unit,
    currentShortBreakColor: Long,
    currentLongBreakColor: Long,
    currentSessionColor: Long,
    onSelectColor: (Long) -> Unit,
) {
    SettingCard(
        onExpand = {
            onExpand("Тема")
        },
        expanded = expanded("Тема"),
        title = "Тема",
        icon = Icons.Outlined.LightMode,
        content = {
            if (showColorDialog) {
                ColorsDialog(
                    title = "Выберите цвет для $selectedColorCardTitle",
                    onDismiss = {
                        onShowColorDialog(false)
                    },
                    onSelectColor = {
                        onShowColorDialog(false)
                        onSelectColor(it)
                    },
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(text = "Цветовая схема сессий")
                ColorsSelection(
                    onSelectSessionColor = {
                        onShowColorDialog(true)
                        onColorCardTitleChange("Сессия фокуса")
                    },
                    onSelectShortBreakColor = {
                        onShowColorDialog(true)
                        onColorCardTitleChange("Короткий перерыв")
                    },
                    onSelectLongBreakColor = {
                        onShowColorDialog(true)
                        onColorCardTitleChange("Длинный перерыв")
                    },
                    currentSessionColor = currentSessionColor,
                    currentShortBreakColor = currentShortBreakColor,
                    currentLongBreakColor = currentLongBreakColor,
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            AutoStartSession(
                title = "Тема приложения (${
                if (darkTheme) {
                        "Тёмная"
                } else {
                        "Светлая"
                }
                })",
                checked = darkTheme,
                onCheckedChange = {
                    onDarkThemeChange(it)
                },
            )
        },
    )
}

@Composable
private fun SoundSelection(
    options: List<String>,
    title: String,
    selectedOption: String,
    onSelectOption: (String) -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            modifier = Modifier.fillMaxWidth(.5f),
            text = title,
        )
        BloomDropDown(
            modifier = Modifier
                .fillMaxWidth(),
            options = options,
            selectedOption = TextFieldState(text = selectedOption),
            onOptionSelected = {
                onSelectOption(it)
            },
        )
    }
}

@Composable
fun AutoStartSession(title: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(text = title)
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
        )
    }
}

@Composable
fun SessionTime(
    modifier: Modifier = Modifier,
    title: String,
    currentValue: String,
    onValueChange: (String) -> Unit,
) {
    BloomInputTextField(
        modifier = modifier,
        textStyle = MaterialTheme.typography.bodyMedium.copy(
            textAlign = TextAlign.Start,
        ),
        label = {
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge.copy(
                    fontWeight = FontWeight.SemiBold,
                ),
            )
        },
        value = TextFieldState(currentValue),
        onValueChange = onValueChange,
        keyboardOptions = KeyboardOptions.Default.copy(
            keyboardType = KeyboardType.Number,
        ),
    )
}

@Composable
fun SettingCard(
    title: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
    onExpand: () -> Unit,
    expanded: Boolean,
) {
    Card(
        modifier = modifier,
        onClick = {
            onExpand()
        },
    ) {
        Column(
            modifier = modifier.padding(16.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = title,
                    )
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleLarge,
                    )
                }

                IconButton(onClick = { onExpand() }) {
                    Icon(
                        imageVector = if (expanded) {
                            Icons.Rounded.KeyboardArrowUp
                        } else {
                            Icons.Rounded.KeyboardArrowDown
                        },
                        contentDescription = null,
                    )
                }
            }
            AnimatedVisibility(expanded) {
                Column {
                    Spacer(modifier = Modifier.height(8.dp))
                    content()
                }
            }
        }
    }
}

@Composable
fun ColorsSelection(
    onSelectSessionColor: (Long) -> Unit,
    onSelectShortBreakColor: (Long) -> Unit,
    onSelectLongBreakColor: (Long) -> Unit,
    currentSessionColor: Long,
    currentShortBreakColor: Long,
    currentLongBreakColor: Long,
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        ColorCard(
            color = currentSessionColor,
            onClick = onSelectSessionColor,
        )
        ColorCard(
            color = currentShortBreakColor,
            onClick = onSelectShortBreakColor,
        )
        ColorCard(
            color = currentLongBreakColor,
            onClick = onSelectLongBreakColor,
        )
    }
}

@Composable
fun ColorCard(modifier: Modifier = Modifier, color: Long, onClick: (Long) -> Unit) {
    Box(
        modifier = modifier
            .size(32.dp)
            .clip(MaterialTheme.shapes.medium)
            .background(Color(color))
            .clickable {
                onClick(color)
            },
    )
}

@Composable
fun ColorsDialog(
    modifier: Modifier = Modifier,
    onDismiss: () -> Unit,
    onSelectColor: (Long) -> Unit,
    title: String,
) {
    AlertDialog(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        icon = {},
        containerColor = MaterialTheme.colorScheme.background,
        onDismissRequest = onDismiss,
        title = {
            Text(
                modifier = Modifier.fillMaxWidth(),
                text = title,
                style = MaterialTheme.typography.titleMedium.copy(
                    textAlign = TextAlign.Center,
                ),
            )
        },
        text = {
            LazyVerticalGrid(
                columns = GridCells.Fixed(4),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                items(sessionColors) {
                    ColorCard(
                        modifier = Modifier
                            .padding(horizontal = 4.dp)
                            .size(48.dp),
                        color = it,
                        onClick = onSelectColor,
                    )
                }
            }
        },
        dismissButton = {},
        confirmButton = {},
    )
}

private val sessionColors = listOf(
    SessionColor,
    ShortBreakColor,
    LongBreakColor,
    Red,
    Green,
    Orange,
    Blue,
    Green,
    LightGreen,
    Yellow,
    LightBlue,
    Pink,
)

/**
 * Settings
 * Focus Sessions
 *  - time for short, long and focus session
 *  - auto start breaks, sessions
 * Sounds
 *  - alarm sound - repeat times
 *  - ticking sound
 * Theme
 *  - for breaks and focus session
 * Hour format
 * Notification
 *  - reminder - last, middle task
 *  - how many minutes to
 *  - alarm name
 *  - add new one
 */
