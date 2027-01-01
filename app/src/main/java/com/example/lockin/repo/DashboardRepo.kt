package com.example.lockin_apekshya.repo

import com.example.lockin_apekshya.model.TaskModel

interface DashboardRepo {
    fun getTasks(uid: String, callback: (List<TaskModel>) -> Unit)
    fun addTask(uid: String, title: String)
    fun setDone(uid: String, taskId: String, done: Boolean)
    fun getSessions(uid: String, callback: (Map<String, Int>) -> Unit)
    fun addStudyMinutes(uid: String, date: String, minutes: Int)
}
