package com.example.lockinkashyabi.model

import com.google.firebase.firestore.Exclude

enum class ChallengeStatus { ACTIVE, COMPLETED, FAILED }

/** Stored at users/{uid}/challenges/{id}. Days are stored as epoch-days (LocalDate.toEpochDay()). */
data class Challenge(
    val id: String = "",
    val title: String = "",
    val subtitle: String = "",
    val totalDays: Int = 7,
    val daysCompleted: Int = 0,
    val startEpochDay: Long = 0L,
    val lastLoggedEpochDay: Long = -1L,
    val status: String = ChallengeStatus.ACTIVE.name,
    val createdAt: Long = 0L
) {
    @get:Exclude
    val statusEnum: ChallengeStatus
        get() = runCatching { ChallengeStatus.valueOf(status) }.getOrDefault(ChallengeStatus.ACTIVE)

    @get:Exclude
    val progress: Float
        get() = if (totalDays <= 0) 0f else (daysCompleted.toFloat() / totalDays).coerceIn(0f, 1f)

    fun isLoggedOn(epochDay: Long) = lastLoggedEpochDay == epochDay

    /** True when a required day passed without being logged. */
    fun hasMissedDay(todayEpochDay: Long): Boolean =
        statusEnum == ChallengeStatus.ACTIVE && daysCompleted < (todayEpochDay - startEpochDay)
}
