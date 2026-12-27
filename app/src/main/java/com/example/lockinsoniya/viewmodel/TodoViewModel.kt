package com.example.lockinsoniya.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.lockinsoniya.model.TodoItem
import com.example.lockinsoniya.repo.StreakRepo
import com.example.lockinsoniya.repo.TodoRepo
import com.example.lockinsoniya.repo.UserSession

class TodoViewModel : ViewModel() {
    private val todoRepo = TodoRepo()
    private val streakRepo = StreakRepo()
    private var uid: String? = null
    private var stopListening: (() -> Unit)? = null

    var tasks by mutableStateOf<List<TodoItem>>(emptyList())
        private set
    var error by mutableStateOf<String?>(null)
        private set

    private val onError: (String) -> Unit = { error = it }

    init {
        UserSession.withUser(onError) { id ->
            uid = id
            stopListening = todoRepo.listen(id, { tasks = it }, onError)
        }
    }

    fun add(title: String, due: String) {
        if (title.isBlank()) {
            error = "Please enter a task title"
            return
        }
        val currentUid = uid
        if (currentUid != null) {
            todoRepo.add(
                currentUid,
                TodoItem(title = title, due = due, colorIndex = tasks.size % 4, createdAt = System.currentTimeMillis()),
                onError
            )
        } else {
            UserSession.withUser(onError) { id ->
                uid = id
                todoRepo.add(
                    id,
                    TodoItem(title = title, due = due, colorIndex = tasks.size % 4, createdAt = System.currentTimeMillis()),
                    onError
                )
            }
        }
    }

    fun edit(taskId: String, title: String, due: String) {
        if (title.isBlank()) {
            error = "Please enter a task title"
            return
        }
        val currentUid = uid
        if (currentUid != null) {
            todoRepo.update(currentUid, taskId, mapOf("title" to title, "due" to due), onError)
        } else {
            UserSession.withUser(onError) { id ->
                uid = id
                todoRepo.update(id, taskId, mapOf("title" to title, "due" to due), onError)
            }
        }
    }

    fun toggle(taskId: String) {
        val currentUid = uid
        if (currentUid != null) {
            val task = tasks.find { it.id == taskId } ?: return
            todoRepo.update(currentUid, taskId, mapOf("done" to !task.done), onError)
            if (!task.done) streakRepo.recordStudy(currentUid, onError)
        } else {
            UserSession.withUser(onError) { id ->
                uid = id
                val task = tasks.find { it.id == taskId } ?: return@withUser
                todoRepo.update(id, taskId, mapOf("done" to !task.done), onError)
                if (!task.done) streakRepo.recordStudy(id, onError)
            }
        }
    }

    fun delete(taskId: String) {
        val currentUid = uid
        if (currentUid != null) {
            todoRepo.delete(currentUid, taskId, onError)
        } else {
            UserSession.withUser(onError) { id ->
                uid = id
                todoRepo.delete(id, taskId, onError)
            }
        }
    }

    override fun onCleared() {
        stopListening?.invoke()
    }
}
