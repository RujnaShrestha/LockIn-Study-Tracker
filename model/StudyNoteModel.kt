package com.example.lockinkashyabi.model

data class StudyNoteModel(
    val id: String = "",
    val title: String = "",
    val subject: String = "",
    val preview: String = "",
    val files: List<String> = emptyList()
)
