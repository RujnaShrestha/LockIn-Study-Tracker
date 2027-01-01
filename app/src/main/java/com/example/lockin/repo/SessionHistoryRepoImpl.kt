package com.example.lockin.repo

import com.example.lockin.model.SessionHistoryModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ServerValue
import com.google.firebase.database.ValueEventListener

class SessionHistoryRepoImpl : SessionHistoryRepo {

    private val uid = FirebaseAuth.getInstance().currentUser?.uid ?: "guest"
    private val database = FirebaseDatabase.getInstance()
    private val ref = database.getReference("sessions").child(uid)

    override fun observeSessions(
        onData: (List<SessionHistoryModel>) -> Unit,
        onError: (String) -> Unit
    ): () -> Unit {
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val list = snapshot.children
                    .mapNotNull { it.getValue(SessionHistoryModel::class.java) }
                    .sortedByDescending { it.startTime }
                onData(list)
            }

            override fun onCancelled(error: DatabaseError) = onError(error.message)
        }
        ref.addValueEventListener(listener)
        return { ref.removeEventListener(listener) }
    }

    override fun addSession(session: SessionHistoryModel, onError: (String) -> Unit) {
        val id = ref.push().key ?: return onError("Could not create an id")
        ref.child(id).setValue(session.copy(id = id))
            .addOnFailureListener { onError(it.message ?: "Could not save session") }

        if (session.subjectId.isNotEmpty()) {
            val minutes = (session.endTime - session.startTime) / 60000
            database.getReference("subjects").child(uid).child(session.subjectId)
                .child("totalMinutes")
                .setValue(ServerValue.increment(minutes))
                .addOnFailureListener { onError(it.message ?: "Could not update subject total") }
        }
    }
}