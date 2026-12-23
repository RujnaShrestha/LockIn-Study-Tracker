package com.example.lockin.repo

import com.example.lockin.model.SubjectModel
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener


class SubjectRepoImpl : SubjectRepo {

    private val ref = FirebaseDatabase.getInstance().getReference("subjects").child("guest")

    override fun observeSubjects(
        onData: (List<SubjectModel>) -> Unit,
        onError: (String) -> Unit
    ): () -> Unit {
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val list = snapshot.children
                    .mapNotNull { it.getValue(SubjectModel::class.java) }
                    .sortedBy { it.order }
                onData(list)
            }

            override fun onCancelled(error: DatabaseError) = onError(error.message)
        }
        ref.addValueEventListener(listener)
        return { ref.removeEventListener(listener) }
    }

    override fun addSubject(subject: SubjectModel, onError: (String) -> Unit) {
        val id = ref.push().key ?: return onError("Could not create an id")
        ref.child(id).setValue(subject.copy(id = id))
            .addOnFailureListener { onError(it.message ?: "Could not add subject") }
    }

    override fun renameSubject(id: String, newName: String, onError: (String) -> Unit) {
        ref.child(id).child("name").setValue(newName)
            .addOnFailureListener { onError(it.message ?: "Could not rename subject") }
    }

    override fun deleteSubject(id: String, onError: (String) -> Unit) {
        ref.child(id).removeValue()
            .addOnFailureListener { onError(it.message ?: "Could not delete subject") }
    }

    override fun saveOrder(orderedIds: List<String>, onError: (String) -> Unit) {

        val updates = mutableMapOf<String, Any>()
        orderedIds.forEachIndexed { index, id -> updates["$id/order"] = index }
        if (updates.isEmpty()) return
        ref.updateChildren(updates)
            .addOnFailureListener { onError(it.message ?: "Could not save order") }
    }
}