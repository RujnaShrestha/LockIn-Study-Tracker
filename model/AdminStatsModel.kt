package com.example.lockin.model

data class AdminUserModel(
    val uid: String = "",
    val name: String = ""
)

data class SubjectShare(
    val name: String,
    val percent: Int
)

data class ActiveUser(
    val name: String,
    val streak: Int,
    val hours: String
)

data class AdminStatsModel(
    val studyHours: String = "0m",
    val activeToday: Int = 0,
    val engagement: Int = 0,
    val dayMinutes: List<Long> = List(7) { 0L },
    val todayIndex: Int = 0,
    val weekChange: Int? = null,
    val topSubjects: List<SubjectShare> = emptyList(),
    val topUsers: List<ActiveUser> = emptyList()
)