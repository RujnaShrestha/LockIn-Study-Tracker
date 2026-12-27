
package com.example.lockinsoniya.repo

import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

object FirebaseProvider {

    private const val DATABASE_URL =
        "https://lockin-910b7-default-rtdb.firebaseio.com"

    fun getUserNode(onReady: (DatabaseReference) -> Unit) {
        try {
            FirebaseApp.getInstance()

            val auth = FirebaseAuth.getInstance()
            val database = FirebaseDatabase.getInstance(DATABASE_URL)

            val currentUser = auth.currentUser

            if (currentUser != null) {
                onReady(
                    database.reference
                        .child("users")
                        .child(currentUser.uid)
                )
            } else {
                auth.signInAnonymously()
                    .addOnSuccessListener { result ->
                        val uid = result.user?.uid

                        if (uid != null) {
                            onReady(
                                database.reference
                                    .child("users")
                                    .child(uid)
                            )
                        }
                    }
            }

        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
