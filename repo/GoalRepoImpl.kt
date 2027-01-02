package com.example.lockin.repo

import com.example.lockin.model.GoalModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class GoalRepoImpl : GoalRepo {

    private val uid = FirebaseAuth.getInstance().currentUser?.uid ?: "guest"
    private val ref = FirebaseDatabase.getInstance().getReference("goals").child(uid)

    override fun observeGoal(
        onData: (GoalModel) -> Unit,
        onError: (String) -> Unit
    ): () -> Unit {
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                onData(snapshot.getValue(GoalModel::class.java) ?: GoalModel())
            }

            override fun onCancelled(error: DatabaseError) = onError(error.message)
        }
        ref.addValueEventListener(listener)
        return { ref.removeEventListener(listener) }
    }

    override fun saveGoal(goal: GoalModel, onSuccess: () -> Unit, onError: (String) -> Unit) {
        ref.setValue(goal)
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener { onError(it.message ?: "Could not save goal") }
    }
}