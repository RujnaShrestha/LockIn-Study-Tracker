package com.example.lockin.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.lockin.model.SessionHistoryModel
import com.example.lockin.repo.SessionHistoryRepo
import com.example.lockin.repo.SessionHistoryRepoImpl
import java.util.Calendar

class SessionHistoryViewModel(private val repo: SessionHistoryRepo = SessionHistoryRepoImpl()) : ViewModel() {

    var sessions by mutableStateOf(emptyList<SessionHistoryModel>())
        private set
    var message by mutableStateOf<String?>(null)
        private set

    private val stopListening = repo.observeSessions(
        onData = { sessions = it },
        onError = { message = it }
    )

    fun addSampleSessions() {
        listOf(
            sample("Calculus", 0, 0, 9, 0, 90),
            sample("Biology", 1, 0, 11, 15, 55),
            sample("History", 2, 1, 16, 0, 80),
            sample("Physics", 1, 9, 10, 0, 120)
        ).forEach { session -> repo.addSession(session) { message = it } }
    }

    private fun sample(
        name: String,
        color: Int,
        daysAgo: Int,
        hour: Int,
        minute: Int,
        length: Int
    ): SessionHistoryModel {
        val start = Calendar.getInstance().apply {
            add(Calendar.DAY_OF_YEAR, -daysAgo)
            set(Calendar.HOUR_OF_DAY, hour)
            set(Calendar.MINUTE, minute)
            set(Calendar.SECOND, 0)
        }.timeInMillis
        return SessionHistoryModel(
            subjectName = name,
            colorIndex = color,
            startTime = start,
            endTime = start + length * 60000L
        )
    }

    fun clearMessage() {
        message = null
    }

    override fun onCleared() = stopListening()
}