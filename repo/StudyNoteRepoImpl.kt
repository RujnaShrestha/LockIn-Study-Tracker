package com.example.lockinkashyabi.repo

import com.example.lockinkashyabi.model.StudyNoteModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class StudyNoteRepoImpl : StudyNoteRepo {
    private val _notes = MutableStateFlow(
        listOf(
            StudyNoteModel(
                "1",
                "Integration by parts",
                "Calculus",
                "u-substitution vs parts, LIATE rule, worked examples from lecture 9.",
                listOf("lecture-9.pdf")
            ),
            StudyNoteModel(
                "2",
                "Cell respiration",
                "Biology",
                "Glycolysis · Krebs · ETC. Remember ATP yield per stage.",
                listOf("diagram.png", "summary.docx")
            ),
            StudyNoteModel(
                "3",
                "Cold War timeline",
                "History",
                "Key events 1947–1991, grouped by decade for the essay.",
                emptyList()
            )
        )
    )

    override fun observeNotes(): Flow<List<StudyNoteModel>> = _notes.asStateFlow()

    override suspend fun addNote(note: StudyNoteModel) {
        val current = _notes.value.toMutableList()
        current.add(0, note)
        _notes.value = current
    }

    override suspend fun deleteNote(id: String) {
        val current = _notes.value.toMutableList()
        current.removeAll { it.id == id }
        _notes.value = current
    }
}
