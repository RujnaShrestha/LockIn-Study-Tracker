package com.example.lockinsoniya.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import com.example.lockinsoniya.model.JournalNote
import com.example.lockinsoniya.repo.JournalRepo
import com.example.lockinsoniya.repo.UserSession

class JournalViewModel : ViewModel() {
    private val repo = JournalRepo()
    private var uid: String? = null
    private var stop: (() -> Unit)? = null

    var notes by mutableStateOf<List<JournalNote>>(emptyList())
        private set
    var error by mutableStateOf<String?>(null)
        private set

    private val onError: (String) -> Unit = { error = it }

    init {
        UserSession.withUser(onError) { id ->
            uid = id
            stop = repo.listen(id, { notes = it }, onError)
        }
    }

    fun add(date: String, text: String) {
        val id = uid ?: run { error = "Not signed in yet"; return }
        repo.add(id, JournalNote(date = date, text = text, createdAt = System.currentTimeMillis()), onError)
    }

    fun edit(noteId: String, text: String) { uid?.let { repo.update(it, noteId, text, onError) } }

    fun delete(noteId: String) { uid?.let { repo.delete(it, noteId, onError) } }

    override fun onCleared() { stop?.invoke() }
}