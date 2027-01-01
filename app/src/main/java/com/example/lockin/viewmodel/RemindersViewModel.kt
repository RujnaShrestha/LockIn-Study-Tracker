package com.example.lockinkashyabi.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lockinkashyabi.model.ReminderModel
import com.example.lockinkashyabi.repo.ReminderRepo
import com.example.lockinkashyabi.repo.ReminderRepoImpl
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class RemindersUiState(
    val reminders: List<ReminderModel> = emptyList(),
    val loading: Boolean = false,
    val showAddDialog: Boolean = false,
    val newTitle: String = "",
    val newSchedule: String = ""
)

class RemindersViewModel(
    val repo: ReminderRepo = ReminderRepoImpl()
) : ViewModel() {

    private val _uiState = MutableStateFlow(RemindersUiState(loading = true))
    val uiState: StateFlow<RemindersUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repo.observeReminders().collect { list ->
                _uiState.update { it.copy(reminders = list, loading = false) }
            }
        }
    }

    fun toggleReminder(reminder: ReminderModel, enabled: Boolean) {
        viewModelScope.launch {
            repo.updateReminder(reminder.copy(enabled = enabled))
        }
    }

    fun openAddDialog() = _uiState.update { it.copy(showAddDialog = true, newTitle = "", newSchedule = "") }
    fun closeAddDialog() = _uiState.update { it.copy(showAddDialog = false) }
    fun onNewTitleChange(title: String) = _uiState.update { it.copy(newTitle = title) }
    fun onNewScheduleChange(schedule: String) = _uiState.update { it.copy(newSchedule = schedule) }

    fun addReminder() {
        val state = _uiState.value
        if (state.newTitle.isBlank()) return
        viewModelScope.launch {
            repo.addReminder(
                ReminderModel(
                    id = System.currentTimeMillis().toString(),
                    title = state.newTitle.trim(),
                    schedule = if (state.newSchedule.isBlank()) "Every day · 8:00 AM" else state.newSchedule.trim(),
                    enabled = true,
                    iconType = "Notifications"
                )
            )
            closeAddDialog()
        }
    }
}
