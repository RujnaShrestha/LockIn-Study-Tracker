package com.example.lockinsoniya.model

data class Streak(
    val current: Int = 0,
    val longest: Int = 0,
    val lastStudyDay: Long = 0L,
    val studyDays: List<Long> = emptyList()
)