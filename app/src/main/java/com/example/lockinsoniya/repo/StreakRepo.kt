package com.example.lockinsoniya.repo

import com.example.lockinsoniya.model.Streak
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.MutableData
import com.google.firebase.database.Transaction
import com.google.firebase.database.ValueEventListener
import java.util.TimeZone

class StreakRepo {
    private fun streakRef(uid: String) =
        FirebaseDatabase.getInstance().getReference("users").child(uid).child("streak")

    fun today(): Long {
        val now = System.currentTimeMillis()
        return (now + TimeZone.getDefault().getOffset(now)) / 86_400_000L
    }


    fun listen(uid: String, onData: (Streak) -> Unit, onError: (String) -> Unit): () -> Unit {
        val ref = streakRef(uid)
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                onData(snapshot.getValue(Streak::class.java) ?: Streak())
            }

            override fun onCancelled(error: DatabaseError) {
                onError(error.message)
            }
        }
        ref.addValueEventListener(listener)
        return { ref.removeEventListener(listener) }
    }


    fun recordStudy(uid: String, onError: (String) -> Unit) {
        val day = today()
        streakRef(uid).runTransaction(object : Transaction.Handler {
            override fun doTransaction(data: MutableData): Transaction.Result {
                val old = data.getValue(Streak::class.java) ?: Streak()
                if (old.lastStudyDay != day) {
                    val current = if (old.lastStudyDay == day - 1) old.current + 1 else 1
                    data.value = Streak(current, maxOf(current, old.longest), day, (old.studyDays + day).takeLast(30))
                }
                return Transaction.success(data)
            }

            override fun onComplete(error: DatabaseError?, committed: Boolean, snapshot: DataSnapshot?) {
                if (error != null) onError(error.message)
            }
        })
    }
}