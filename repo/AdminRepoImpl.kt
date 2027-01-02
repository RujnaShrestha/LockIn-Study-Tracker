package com.example.lockin.repo

import com.example.lockin.model.AdminUserModel
import com.example.lockin.model.SessionHistoryModel
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class AdminRepoImpl : AdminRepo {

    private val database = FirebaseDatabase.getInstance()

    override fun observeUsers(
        onData: (List<AdminUserModel>) -> Unit,
        onError: (String) -> Unit
    ): () -> Unit = listen("users", onError) { snapshot ->
        val users = snapshot.children
            .filter { it.child("role").value != "admin" }
            .map { user ->
                val name = listOf("name", "fullName", "username", "email")
                    .firstNotNullOfOrNull { user.child(it).value as? String }
                AdminUserModel(user.key.orEmpty(), name ?: "Unknown user")
            }
        onData(users)
    }

    override fun observeAllSessions(
        onData: (Map<String, List<SessionHistoryModel>>) -> Unit,
        onError: (String) -> Unit
    ): () -> Unit = listen("sessions", onError) { snapshot ->
        val all = snapshot.children.associate { user ->
            user.key.orEmpty() to user.children.mapNotNull { it.getValue(SessionHistoryModel::class.java) }
        }
        onData(all)
    }

    private fun listen(
        path: String,
        onError: (String) -> Unit,
        onSnapshot: (DataSnapshot) -> Unit
    ): () -> Unit {
        val ref = database.getReference(path)
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) = onSnapshot(snapshot)
            override fun onCancelled(error: DatabaseError) = onError("$path: ${error.message}")
        }
        ref.addValueEventListener(listener)
        return { ref.removeEventListener(listener) }
    }
}