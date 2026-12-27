package com.example.lockin_safalta.repo

import com.example.lockin_safalta.model.MotivationModel
import com.google.firebase.database.*

class MotivationRepoImpl : MotivationRepo {

    private val database = FirebaseDatabase.getInstance()
        .getReference("motivations")

    override fun addMotivation(
        motivation: MotivationModel,
        callback: (Boolean, String) -> Unit
    ) {
        val id = database.push().key ?: run {
            callback(false, "Failed to generate ID")
            return
        }

        val newMotivation = motivation.copy(id = id)

        database.child(id).setValue(newMotivation)
            .addOnSuccessListener {
                callback(true, "Motivation added successfully")
            }
            .addOnFailureListener {
                callback(false, it.message ?: "Failed to add motivation")
            }
    }

    override fun getAllMotivations(
        callback: (List<MotivationModel>) -> Unit
    ) {
        database.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val list = mutableListOf<MotivationModel>()

                for (child in snapshot.children) {
                    val motivation =
                        child.getValue(MotivationModel::class.java)

                    motivation?.let { list.add(it) }
                }

                callback(list)
            }

            override fun onCancelled(error: DatabaseError) {
                callback(emptyList())
            }
        })
    }

    override fun updateMotivation(
        motivation: MotivationModel,
        callback: (Boolean, String) -> Unit
    ) {
        if (motivation.id.isBlank()) {
            callback(false, "Invalid motivation ID")
            return
        }

        database.child(motivation.id).setValue(motivation)
            .addOnSuccessListener {
                callback(true, "Motivation updated successfully")
            }
            .addOnFailureListener {
                callback(false, it.message ?: "Failed to update motivation")
            }
    }

    override fun deleteMotivation(
        id: String,
        callback: (Boolean, String) -> Unit
    ) {
        if (id.isBlank()) {
            callback(false, "Invalid motivation ID")
            return
        }

        database.child(id).removeValue()
            .addOnSuccessListener {
                callback(true, "Motivation deleted successfully")
            }
            .addOnFailureListener {
                callback(false, it.message ?: "Failed to delete motivation")
            }
    }
}