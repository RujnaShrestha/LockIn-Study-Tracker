package com.example.lockinsoniya.repo

import com.example.lockinsoniya.model.TodoItem
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class TodoRepo {
    private fun tasks(uid: String) =
        FirebaseDatabase.getInstance().getReference("users").child(uid).child("tasks")


    fun listen(uid: String, onData: (List<TodoItem>) -> Unit, onError: (String) -> Unit): () -> Unit {
        val ref = tasks(uid)
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val list = snapshot.children.mapNotNull { it.getValue(TodoItem::class.java) }
                onData(list.sortedByDescending { it.createdAt })
            }

            override fun onCancelled(error: DatabaseError) {
                onError(error.message)
            }
        }
        ref.addValueEventListener(listener)
        return { ref.removeEventListener(listener) }
    }


    fun add(uid: String, item: TodoItem, onError: (String) -> Unit) {
        val ref = tasks(uid).push()
        ref.setValue(item.copy(id = ref.key ?: return))
            .addOnFailureListener { onError(it.message ?: "Could not add task") }
    }


    fun update(uid: String, id: String, fields: Map<String, Any>, onError: (String) -> Unit) {
        tasks(uid).child(id).updateChildren(fields)
            .addOnFailureListener { onError(it.message ?: "Could not update task") }
    }

    fun delete(uid: String, id: String, onError: (String) -> Unit) {
        tasks(uid).child(id).removeValue()
            .addOnFailureListener { onError(it.message ?: "Could not delete task") }
    }
}