package com.example.lockinsoniya.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.lockinsoniya.model.Streak
import com.example.lockinsoniya.repo.StreakRepo
import com.example.lockinsoniya.repo.UserSession

class StreakViewModel : ViewModel() {
    private val repo = StreakRepo()
    private var stopListening: (() -> Unit)? = null

    var streak by mutableStateOf(Streak())
        private set
    var error by mutableStateOf<String?>(null)
        private set

    init {
        UserSession.withUser({ error = it }) { id ->
            stopListening = repo.listen(id, { streak = it }, { error = it })
        }
    }

    val currentStreak: Int
        get() = if (streak.lastStudyDay >= repo.today() - 1) streak.current else 0

    val weekDone: List<Boolean>
        get() {
            val today = repo.today()
            val monday = today - (today + 3) % 7
            return (0..6).map { (monday + it) in streak.studyDays }
        }

    override fun onCleared() {
        stopListening?.invoke()
    }
}