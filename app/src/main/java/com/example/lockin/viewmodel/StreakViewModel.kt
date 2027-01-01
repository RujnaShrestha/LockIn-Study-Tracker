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
        get() = streak.current

    val longestStreak: Int
        get() = streak.longest

    val weekDone: List<Boolean>
        get() {
            val records = streak.checkedDates.associateWith { true }
            return StreakRepository.calculateWeekDoneHistory(records)
        }

    fun toggleDay(index: Int) {
        UserSession.withUser({ error = it }) { id ->
            repo.toggleDayIndex(id, index, { error = it })
        }
    }

    override fun onCleared() {
        stopListening?.invoke()
    }
}
