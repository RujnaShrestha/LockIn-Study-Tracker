package com.example.lockin.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.lockin.model.SubjectModel
import com.example.lockin.repo.SubjectRepo
import com.example.lockin.repo.SubjectRepoImpl

// Holds the screen's data and rules. The UI never talks to Firebase directly.
class SubjectViewModel(private val repo: SubjectRepo = SubjectRepoImpl()) : ViewModel() {

    var subjects by mutableStateOf(emptyList<SubjectModel>())
        private set
    var message by mutableStateOf<String?>(null)   // shown as a Toast
        private set

    private val stopListening = repo.observeSubjects(
        onData = { subjects = it },
        onError = { message = it }
    )

    // Returns true if accepted, so the UI knows it can clear the text field
    fun addSubject(name: String, colorIndex: Int): Boolean {
        val clean = name.trim()
        if (!isValid(clean)) return false
        val nextOrder = (subjects.maxOfOrNull { it.order } ?: -1) + 1
        repo.addSubject(
            SubjectModel(name = clean, colorIndex = colorIndex, order = nextOrder)
        ) { message = it }
        return true
    }

    fun renameSubject(id: String, newName: String): Boolean {
        val clean = newName.trim()
        if (!isValid(clean, ignoreId = id)) return false
        repo.renameSubject(id, clean) { message = it }
        return true
    }

    fun deleteSubject(id: String) = repo.deleteSubject(id) { message = it }

    fun reorder(orderedIds: List<String>) = repo.saveOrder(orderedIds) { message = it }

    fun clearMessage() {
        message = null
    }

    // Name must not be empty and must be unique (ignores capital/small letters)
    private fun isValid(name: String, ignoreId: String? = null): Boolean {
        if (name.isEmpty()) {
            message = "Enter a subject name"
            return false
        }
        if (subjects.any { it.id != ignoreId && it.name.equals(name, ignoreCase = true) }) {
            message = "\"$name\" already exists"
            return false
        }
        return true
    }

    override fun onCleared() = stopListening()
}