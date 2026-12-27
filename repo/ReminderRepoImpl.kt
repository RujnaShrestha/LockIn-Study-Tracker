package com.example.lockinkashyabi.repo

import com.example.lockinkashyabi.model.ReminderModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class ReminderRepoImpl : ReminderRepo {
    private val _reminders = MutableStateFlow(
        listOf(
            ReminderModel("1", "Study session", "Every day - 6:00 PM", true, "Schedule"),
            ReminderModel("2", "Unfinished tasks", "Every day - 8:00 PM", true, "Checklist"),
            ReminderModel("3", "Daily goal not met", "Every day - 9:00 PM", true, "Goal"),
            ReminderModel("4", "Weekend review", "Sat - 10:00 AM", false, "Notifications")
        )
    )

    override fun observeReminders(): Flow<List<ReminderModel>> = _reminders.asStateFlow()

    override suspend fun updateReminder(reminder: ReminderModel) {
        val current = _reminders.value.toMutableList()
        val index = current.indexOfFirst { it.id == reminder.id }
        if (index != -1) {
            current[index] = reminder
            _reminders.value = current
        }
    }

    override suspend fun addReminder(reminder: ReminderModel) {
        val current = _reminders.value.toMutableList()
        current.add(reminder)
        _reminders.value = current
    }

    override suspend fun deleteReminder(id: String) {
        val current = _reminders.value.toMutableList()
        current.removeAll { it.id == id }
        _reminders.value = current
    }
}
