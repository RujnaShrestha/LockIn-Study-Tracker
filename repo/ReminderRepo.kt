package com.example.lockinkashyabi.repo

import com.example.lockinkashyabi.model.ReminderModel
import kotlinx.coroutines.flow.Flow

interface ReminderRepo {
    fun observeReminders(): Flow<List<ReminderModel>>
    suspend fun updateReminder(reminder: ReminderModel)
    suspend fun addReminder(reminder: ReminderModel)
    suspend fun deleteReminder(id: String)
}
