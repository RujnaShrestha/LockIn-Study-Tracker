package com.example.lockinsoniya.repo

import com.example.lockinsoniya.model.StudySession
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class SessionRepo {
    private fun sessions(uid: String) =
        FirebaseDatabase.getInstance().getReference("sessions").child(uid)

    fun listen(uid: String, onData: (List<StudySession>) -> Unit, onError: (String) -> Unit): () -> Unit {
        val ref = sessions(uid)
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val list = snapshot.children.mapNotNull { it.getValue(StudySession::class.java) }
                onData(list.sortedBy { it.startTime })
            }

            override fun onCancelled(error: DatabaseError) = onError(error.message)
        }
        ref.addValueEventListener(listener)
        return { ref.removeEventListener(listener) }
    }

    fun add(uid: String, session: StudySession, onError: (String) -> Unit) {
        val ref = sessions(uid).push()
        ref.setValue(session.copy(id = ref.key ?: return))
            .addOnFailureListener { onError(it.message ?: "Could not save session") }
    }
}