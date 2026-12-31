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
    private var firstLoad = true

    var tasks by mutableStateOf<List<TodoItem>>(emptyList())
        private set
    var error by mutableStateOf<String?>(null)
        private set

    private val onError: (String) -> Unit = { error = it }

    init {
        UserSession.withUser(onError) { id ->
            uid = id
            stopListening = todoRepo.listen(id, { list ->
                tasks = list
                if (firstLoad) {
                    firstLoad = false
                    if (list.isEmpty()) addSampleTasks(id)
                }
            }, onError)
        }
    }

    private fun addSampleTasks(id: String) {
        val now = System.currentTimeMillis()
        listOf(
            TodoItem(title = "Finish calculus problem set", due = "Today · 6:00 PM", colorIndex = 0, createdAt = now),
            TodoItem(title = "Read chapter 7 – Biology", due = "Tomorrow", colorIndex = 1, createdAt = now - 1),
            TodoItem(title = "Draft history essay outline", due = "Wed 4 Nov", colorIndex = 2, createdAt = now - 2),
            TodoItem(title = "Prepare physics quiz notes", due = "Fri 6 Nov", colorIndex = 3, createdAt = now - 3),
            TodoItem(title = "Submit lab report", due = "Mon 2 Nov", colorIndex = 1, done = true, createdAt = now - 4)
        ).forEach { todoRepo.add(id, it, onError) }
    }

    fun add(title: String, due: String) {
        val id = uid ?: run { error = "Not signed in yet"; return }
        todoRepo.add(id, TodoItem(title = title, due = due, colorIndex = tasks.size % 4), onError)
    }

    fun edit(taskId: String, title: String, due: String) {
        val id = uid ?: return
        todoRepo.update(id, taskId, mapOf("title" to title, "due" to due), onError)
    }

    fun toggle(taskId: String) {
        val id = uid ?: return
        val task = tasks.find { it.id == taskId } ?: return
        todoRepo.update(id, taskId, mapOf("done" to !task.done, "completedAt" to if (task.done) 0L else System.currentTimeMillis()), onError)
        if (!task.done) streakRepo.recordStudy(id, onError)
    }

    fun delete(taskId: String) {
        val id = uid ?: return
        todoRepo.delete(id, taskId, onError)
    }

    override fun onCleared() {
        stopListening?.invoke()
    }
}