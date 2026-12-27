package com.example.lockinsoniya.repo

import com.example.lockinsoniya.model.Streak
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone

class StreakRepo {
    private fun streakRef(uid: String) =
        FirebaseDatabase.getInstance().getReference("users").child(uid).child("streak")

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
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        sdf.timeZone = TimeZone.getDefault()
        val todayStr = sdf.format(Calendar.getInstance().time)

        val ref = streakRef(uid)
        ref.get().addOnSuccessListener { snapshot ->
            val streak = snapshot.getValue(Streak::class.java) ?: Streak()
            if (todayStr !in streak.checkedDates) {
                val updatedDates = (streak.checkedDates + todayStr).distinct()
                ref.setValue(Streak(checkedDates = updatedDates))
                    .addOnFailureListener { onError(it.message ?: "Failed to update streak") }
            }
        }.addOnFailureListener {
            onError(it.message ?: "Failed to fetch streak")
        }
    }

    fun toggleDayIndex(uid: String, index: Int, onError: (String) -> Unit) {
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        sdf.timeZone = TimeZone.getDefault()
        val cal = Calendar.getInstance()
        cal.timeZone = TimeZone.getDefault()
        cal.firstDayOfWeek = Calendar.MONDAY
        cal.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY)
        cal.add(Calendar.DAY_OF_MONTH, index)
        val dateStr = sdf.format(cal.time)

        val ref = streakRef(uid)
        ref.get().addOnSuccessListener { snapshot ->
            val streak = snapshot.getValue(Streak::class.java) ?: Streak()
            val updatedDates = if (dateStr in streak.checkedDates) {
                streak.checkedDates - dateStr
            } else {
                (streak.checkedDates + dateStr).distinct()
            }
            ref.setValue(Streak(checkedDates = updatedDates))
                .addOnFailureListener { onError(it.message ?: "Failed to update streak") }
        }.addOnFailureListener {
            onError(it.message ?: "Failed to fetch streak")
        }
    }
}
