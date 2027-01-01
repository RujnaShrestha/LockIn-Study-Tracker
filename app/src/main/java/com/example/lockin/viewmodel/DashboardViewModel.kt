package com.example.lockin_apekshya.viewmodel

import androidx.lifecycle.ViewModel
import com.example.lockin_apekshya.model.TaskModel
import com.example.lockin_apekshya.repo.DashboardRepo
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class DashboardViewModel(val repo: DashboardRepo) : ViewModel() {
    fun getTasks(uid: String, callback: (List<TaskModel>) -> Unit) {
        repo.getTasks(uid, callback)
    }

    fun addTask(uid: String, title: String) {
        repo.addTask(uid, title)
    }

    fun setDone(uid: String, taskId: String, done: Boolean) {
        repo.setDone(uid, taskId, done)
    }

    fun getSessions(uid: String, callback: (Map<String, Int>) -> Unit) {
        repo.getSessions(uid, callback)
    }

    fun addStudyMinutes(uid: String, minutes: Int) {
        repo.addStudyMinutes(uid, dateKey(Calendar.getInstance()), minutes)
    }

    fun todayMinutes(sessions: Map<String, Int>): Int {
        return sessions[dateKey(Calendar.getInstance())] ?: 0
    }

    // days in a row with study time; today not studied yet does not break it
    fun streak(sessions: Map<String, Int>): Int {
        val day = Calendar.getInstance()
        if (todayMinutes(sessions) == 0) day.add(Calendar.DATE, -1)
        var count = 0
        while ((sessions[dateKey(day)] ?: 0) > 0) {
            count++
            day.add(Calendar.DATE, -1)
        }
        return count
    }

    private fun dateKey(day: Calendar): String {
        return SimpleDateFormat("yyyy-MM-dd", Locale.US).format(day.time)
    }
}
