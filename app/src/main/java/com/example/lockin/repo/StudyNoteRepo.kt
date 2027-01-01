package com.example.lockinkashyabi.repo

import com.example.lockinkashyabi.model.StudyNoteModel
import kotlinx.coroutines.flow.Flow

interface StudyNoteRepo {
    fun observeNotes(): Flow<List<StudyNoteModel>>
    suspend fun addNote(note: StudyNoteModel)
    suspend fun deleteNote(id: String)
}
