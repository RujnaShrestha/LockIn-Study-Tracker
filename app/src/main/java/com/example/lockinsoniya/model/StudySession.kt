package com.example.lockinsoniya.model

data class StudySession(
    val id: String = "",
    val subjectId: String = "",
    val subjectName: String = "",
    val colorIndex: Int = 0,
    val startTime: Long = 0L,
    val endTime: Long = 0L
)