package com.example.lockin_apekshya.repo

import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ServerValue
import com.google.firebase.database.ValueEventListener
import com.example.lockin_apekshya.model.TaskModel

class DashboardRepoImpl : DashboardRepo {
    private val database = FirebaseDatabase.getInstance()
    private val tasks = database.getReference("tasks")
    private val sessions = database.getReference("sessions")

    override fun getTasks(uid: String, callback: (List<TaskModel>) -> Unit) {
        tasks.child(uid).addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                callback(snapshot.children.mapNotNull { it.getValue(TaskModel::class.java) })
            }

            override fun onCancelled(error: DatabaseError) {
                callback(emptyList())
            }
        })
    }

    override fun addTask(uid: String, title: String) {
        val id = tasks.child(uid).push().key.toString()
        tasks.child(uid).child(id).setValue(TaskModel(id, title))
    }

    override fun setDone(uid: String, taskId: String, done: Boolean) {
        tasks.child(uid).child(taskId).child("done").setValue(done)
    }

    override fun getSessions(uid: String, callback: (Map<String, Int>) -> Unit) {
        sessions.child(uid).addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                callback(snapshot.children.associate { it.key.toString() to (it.getValue(Int::class.java) ?: 0) })
            }

            override fun onCancelled(error: DatabaseError) {
                callback(emptyMap())
            }
        })
    }

    override fun addStudyMinutes(uid: String, date: String, minutes: Int) {
        sessions.child(uid).child(date).setValue(ServerValue.increment(minutes.toLong()))
    }
}
