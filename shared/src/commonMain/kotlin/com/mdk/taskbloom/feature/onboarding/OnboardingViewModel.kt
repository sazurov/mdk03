
package com.mdk.taskbloom.feature.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mdk.taskbloom.core.domain.repository.settings.SettingsRepository
import com.mdk.taskbloom.core.utils.UiEvents
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class OnboardingViewModel(
    private val settingsRepository: SettingsRepository,
) : ViewModel() {
    private val _eventsFlow = Channel<UiEvents>(Channel.UNLIMITED)
    val eventsFlow = _eventsFlow.receiveAsFlow()

    private val _username = MutableStateFlow("")
    val username = _username.asStateFlow()
    fun setUsername(username: String) {
        _username.value = username
    }

    fun saveUsername() {
        viewModelScope.launch {
            settingsRepository.saveUsername(username.value.trim())
            settingsRepository.toggleReminder(1)
            _eventsFlow.send(UiEvents.Navigation)
        }
    }

    val typeWriterTextParts = listOf(
        "быть сосредоточенным",
        "быть здесь и сейчас",
        "концентрироваться",
        "быть эффективным",
        "быть продуктивным",
        "доводить дела до конца",
        "быть эффективным",
        "быть организованным",
        "быть целеустремлённым",
        "быть дисциплинированным",
        "быть мотивированным",
        "быть последовательным",
        "быть внимательным",
    )
}
