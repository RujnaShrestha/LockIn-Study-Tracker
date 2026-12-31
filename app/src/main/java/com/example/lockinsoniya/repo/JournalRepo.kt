package com.example.lockinsoniya.repo

import com.example.lockinsoniya.model.JournalNote
import com.google.firebase.database.*

class JournalRepo {
    private fun journal(uid: String) =
        FirebaseDatabase.getInstance().getReference("users").child(uid).child("journal")

    fun listen(uid: String, onData: (List<JournalNote>) -> Unit, onError: (String) -> Unit): () -> Unit {
        val ref = journal(uid)
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val list = snapshot.children.mapNotNull { it.getValue(JournalNote::class.java) }
                onData(list.sortedByDescending { it.createdAt })
            }
            override fun onCancelled(error: DatabaseError) = onError(error.message)
        }
        ref.addValueEventListener(listener)
        return { ref.removeEventListener(listener) }
    }

    fun add(uid: String, note: JournalNote, onError: (String) -> Unit) {
        val ref = journal(uid).push()
        ref.setValue(note.copy(id = ref.key ?: return))
            .addOnFailureListener { onError(it.message ?: "Could not save") }
    }

    fun update(uid: String, id: String, text: String, onError: (String) -> Unit) {
        journal(uid).child(id).child("text").setValue(text)
            .addOnFailureListener { onError(it.message ?: "Could not update") }
    }

    fun delete(uid: String, id: String, onError: (String) -> Unit) {
        journal(uid).child(id).removeValue()
            .addOnFailureListener { onError(it.message ?: "Could not delete") }
    }
}