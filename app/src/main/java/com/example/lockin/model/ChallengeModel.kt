package com.example.lockinkashyabi.model

enum class ChallengeStatus { ACTIVE, COMPLETED, FAILED }

data class ChallengeModel(
    val id: String = "",
    val title: String = "",
    val subtitle: String = "",
    val totalDays: Int = 7,
    val daysCompleted: Int = 0,
    val startEpochDay: Long = 0L,
    val lastLoggedEpochDay: Long = -1L,
    val status: String = ChallengeStatus.ACTIVE.name,
    val createdAt: Long = System.currentTimeMillis()
) {
    val statusEnum: ChallengeStatus
        get() = try {
            ChallengeStatus.valueOf(status)
        } catch (_: Exception) {
            ChallengeStatus.ACTIVE
        }

    val progress: Float
        get() = if (totalDays <= 0) 0f else (daysCompleted.toFloat() / totalDays).coerceIn(0f, 1f)

    fun isLoggedOn(epochDay: Long): Boolean = lastLoggedEpochDay == epochDay

    fun hasMissedDay(todayEpochDay: Long): Boolean {
        if (statusEnum != ChallengeStatus.ACTIVE) return false
        val expectedDayToLog = startEpochDay + daysCompleted
        return todayEpochDay > expectedDayToLog && lastLoggedEpochDay < (todayEpochDay - 1)
    }
}
