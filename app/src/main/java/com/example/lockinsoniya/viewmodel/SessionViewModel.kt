package com.example.lockinsoniya.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.lockinsoniya.model.StudySession
import com.example.lockinsoniya.model.TodoItem
import com.example.lockinsoniya.repo.SessionRepo
import com.example.lockinsoniya.repo.TodoRepo
import com.example.lockinsoniya.repo.UserSession


class SessionViewModel : ViewModel() {
    private val sessionRepo = SessionRepo()
    private val todoRepo = TodoRepo()
    private var stopSessions: (() -> Unit)? = null
    private var stopTasks: (() -> Unit)? = null
    private var firstLoad = true

    var sessions by mutableStateOf<List<StudySession>>(emptyList())
        private set
    var tasks by mutableStateOf<List<TodoItem>>(emptyList())
        private set
    var error by mutableStateOf<String?>(null)
        private set

    private val onError: (String) -> Unit = { error = it }

    init {
        UserSession.withUser(onError) { uid ->
            stopSessions = sessionRepo.listen(uid, { list ->
                sessions = list
                if (firstLoad) {
                    firstLoad = false
                    if (list.isEmpty()) addSampleSessions(uid)
                }
            }, onError)
            stopTasks = todoRepo.listen(uid, { tasks = it }, onError)
        }
    }

     private fun addSampleSessions(uid: String) {
        val hour = 3_600_000L
        val now = System.currentTimeMillis()
        listOf(
            Triple("Calculus", 0, 2), Triple("Biology", 1, 1), Triple("History", 8, 1),
            Triple("Calculus", 15, 3), Triple("Biology", 22, 2), Triple("Calculus", 36, 1)
        ).forEachIndexed { i, (name, daysAgo, hours) ->
            val end = now - daysAgo * 24 * hour
            sessionRepo.add(
                uid,
                StudySession(subjectName = name, colorIndex = i % 3, startTime = end - hours * hour, endTime = end),
                onError
            )
        }
    }

    override fun onCleared() {
        stopSessions?.invoke()
        stopTasks?.invoke()
    }
}