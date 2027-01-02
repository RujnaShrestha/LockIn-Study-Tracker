package com.example.lockin.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.lockin.model.GoalModel
import com.example.lockin.model.SessionHistoryModel
import com.example.lockin.repo.GoalRepo
import com.example.lockin.repo.GoalRepoImpl
import com.example.lockin.repo.SessionHistoryRepo
import com.example.lockin.repo.SessionHistoryRepoImpl
import java.util.Calendar

class GoalViewModel(
    private val goalRepo: GoalRepo = GoalRepoImpl(),
    private val sessionRepo: SessionHistoryRepo = SessionHistoryRepoImpl()
) : ViewModel() {

    var goal by mutableStateOf(GoalModel())
        private set
    var message by mutableStateOf<String?>(null)
        private set
    private var sessions by mutableStateOf(emptyList<SessionHistoryModel>())

    private val stopGoal = goalRepo.observeGoal(
        onData = { goal = it },
        onError = { message = it }
    )
    private val stopSessions = sessionRepo.observeSessions(
        onData = { sessions = it },
        onError = { message = it }
    )

    val todayMinutes: Int
        get() {
            val midnight = Calendar.getInstance().apply {
                set(Calendar.HOUR_OF_DAY, 0)
                set(Calendar.MINUTE, 0)
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
            }.timeInMillis
            return sessions
                .filter { it.startTime >= midnight }
                .sumOf { (it.endTime - it.startTime) / 60000 }
                .toInt()
        }

    fun saveGoal(minutes: Int) {
        goalRepo.saveGoal(
            GoalModel(minutes),
            onSuccess = { message = "Goal saved" },
            onError = { message = it }
        )
    }

    fun clearMessage() {
        message = null
    }

    override fun onCleared() {
        stopGoal()
        stopSessions()
    }
}