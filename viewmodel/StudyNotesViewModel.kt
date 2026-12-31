package com.example.lockinkashyabi.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lockinkashyabi.model.StudyNoteModel
import com.example.lockinkashyabi.repo.StudyNoteRepo
import com.example.lockinkashyabi.repo.StudyNoteRepoImpl
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class StudyNotesUiState(
    val notes: List<StudyNoteModel> = emptyList(),
    val query: String = "",
    val filter: String = "All",
    val loading: Boolean = false,
    val showAddDialog: Boolean = false,
    val newTitle: String = "",
    val newSubject: String = "Calculus",
    val newPreview: String = ""
)

class StudyNotesViewModel(
    val repo: StudyNoteRepo = StudyNoteRepoImpl()
) : ViewModel() {

    private val _uiState = MutableStateFlow(StudyNotesUiState(loading = true))
    val uiState: StateFlow<StudyNotesUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repo.observeNotes().collect { notes ->
                _uiState.update { it.copy(notes = notes, loading = false) }
            }
        }
    }

    fun onQueryChange(q: String) = _uiState.update { it.copy(query = q) }
    fun onFilterChange(f: String) = _uiState.update { it.copy(filter = f) }

    fun openAddDialog() = _uiState.update { it.copy(showAddDialog = true, newTitle = "", newSubject = "Calculus", newPreview = "") }
    fun closeAddDialog() = _uiState.update { it.copy(showAddDialog = false) }
    fun onNewTitleChange(t: String) = _uiState.update { it.copy(newTitle = t) }
    fun onNewSubjectChange(s: String) = _uiState.update { it.copy(newSubject = s) }
    fun onNewPreviewChange(p: String) = _uiState.update { it.copy(newPreview = p) }

    fun addNote() {
        val s = _uiState.value
        if (s.newTitle.isBlank()) return
        viewModelScope.launch {
            repo.addNote(
                StudyNoteModel(
                    id = System.currentTimeMillis().toString(),
                    title = s.newTitle.trim(),
                    subject = s.newSubject,
                    preview = s.newPreview.trim(),
                    files = emptyList()
                )
            )
            closeAddDialog()
        }
    }

    fun deleteNote(id: String) {
        viewModelScope.launch {
            repo.deleteNote(id)
        }
    }
}
