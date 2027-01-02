package com.example.lockin.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.lockin.model.ActiveUser
import com.example.lockin.model.AdminStatsModel
import com.example.lockin.model.AdminUserModel
import com.example.lockin.model.SessionHistoryModel
import com.example.lockin.model.SubjectShare
import com.example.lockin.repo.AdminRepo
import com.example.lockin.repo.AdminRepoImpl
import java.util.Calendar
import kotlin.math.roundToInt

class AdminStudyViewModel(private val repo: AdminRepo = AdminRepoImpl()) : ViewModel() {

    private var users by mutableStateOf(emptyList<AdminUserModel>())
    private var sessions by mutableStateOf(emptyMap<String, List<SessionHistoryModel>>())

    var selectedTab by mutableStateOf("Week")
    var message by mutableStateOf<String?>(null)
        private set

    private val stopUsers = repo.observeUsers(
        onData = { users = it },
        onError = { message = it }
    )
    private val stopSessions = repo.observeAllSessions(
        onData = { sessions = it },
        onError = { message = it }
    )

    val stats: AdminStatsModel
        get() {
            val now = System.currentTimeMillis()
            val today = startOfDay(now)
            val todayIndex = weekdayIndex(now)
            val weekStart = addDays(today, -todayIndex)
            val periodStart = when (selectedTab) {
                "Week" -> weekStart
                "Month" -> Calendar.getInstance().apply {
                    timeInMillis = today
                    set(Calendar.DAY_OF_MONTH, 1)
                }.timeInMillis
                else -> 0L
            }

            val byUser = users.associateWith { sessions[it.uid].orEmpty() }
            val all = byUser.values.flatten()
            val period = all.filter { it.startTime >= periodStart }
            val total = period.sumOf { minutes(it) }

            val dayMinutes = MutableList(7) { 0L }
            period.forEach { dayMinutes[weekdayIndex(it.startTime)] += minutes(it) }

            val thisWeek = all.filter { it.startTime >= weekStart }.sumOf { minutes(it) }
            val lastWeek = all
                .filter { it.startTime >= addDays(weekStart, -7) && it.startTime <= addDays(now, -7) }
                .sumOf { minutes(it) }

            val active = byUser.values.count { list -> list.any { it.startTime >= periodStart } }

            val topSubjects = period
                .groupBy { it.subjectName.trim().lowercase() }
                .values
                .sortedByDescending { list -> list.sumOf { minutes(it) } }
                .take(3)
                .map { list ->
                    val share = list.sumOf { minutes(it) } * 100.0 / total.coerceAtLeast(1)
                    SubjectShare(list.first().subjectName, share.roundToInt())
                }

            val topUsers = byUser
                .map { (user, list) ->
                    val studied = list.filter { it.startTime >= periodStart }.sumOf { minutes(it) }
                    Triple(user.name, streak(list, today), studied)
                }
                .filter { it.third > 0 }
                .sortedWith(
                    compareByDescending<Triple<String, Int, Long>> { it.second }
                        .thenByDescending { it.third }
                )
                .take(3)
                .map { ActiveUser(it.first, it.second, hoursText(it.third)) }

            return AdminStatsModel(
                studyHours = hoursText(total),
                activeToday = byUser.values.count { list -> list.any { it.startTime >= today } },
                engagement = if (users.isEmpty()) 0 else active * 100 / users.size,
                dayMinutes = dayMinutes,
                todayIndex = todayIndex,
                weekChange = if (selectedTab == "Week" && lastWeek > 0) {
                    ((thisWeek - lastWeek) * 100 / lastWeek).toInt()
                } else null,
                topSubjects = topSubjects,
                topUsers = topUsers
            )
        }

    fun report(): String {
        val data = stats
        return buildString {
            appendLine("LockIn activity report ($selectedTab)")
            appendLine("Study hours: ${data.studyHours}")
            appendLine("Active today: ${data.activeToday}")
            appendLine("Engagement: ${data.engagement}%")
            appendLine()
            appendLine("Most studied subjects")
            data.topSubjects.forEach { appendLine("- ${it.name}: ${it.percent}%") }
            appendLine()
            appendLine("Most active users")
            data.topUsers.forEach { appendLine("- ${it.name}: ${it.streak}d streak, ${it.hours}") }
        }
    }

    fun clearMessage() {
        message = null
    }

    override fun onCleared() {
        stopUsers()
        stopSessions()
    }

    private fun minutes(session: SessionHistoryModel) = (session.endTime - session.startTime) / 60000

    private fun hoursText(minutes: Long) = if (minutes < 60) "${minutes}m" else "${minutes / 60}h"

    private fun startOfDay(time: Long): Long = Calendar.getInstance().apply {
        timeInMillis = time
        set(Calendar.HOUR_OF_DAY, 0)
        set(Calendar.MINUTE, 0)
        set(Calendar.SECOND, 0)
        set(Calendar.MILLISECOND, 0)
    }.timeInMillis

    private fun addDays(time: Long, days: Int): Long = Calendar.getInstance().apply {
        timeInMillis = time
        add(Calendar.DAY_OF_YEAR, days)
    }.timeInMillis

    private fun weekdayIndex(time: Long): Int {
        val day = Calendar.getInstance().apply { timeInMillis = time }.get(Calendar.DAY_OF_WEEK)
        return (day + 5) % 7
    }

    private fun streak(list: List<SessionHistoryModel>, today: Long): Int {
        val days = list.map { startOfDay(it.startTime) }.toSet()
        var day = if (today in days) today else addDays(today, -1)
        var count = 0
        while (day in days) {
            count++
            day = addDays(day, -1)
        }
        return count
    }
}