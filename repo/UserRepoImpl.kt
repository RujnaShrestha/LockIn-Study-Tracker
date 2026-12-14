package com.example.lockin_safalta.repo

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class UserRepoImpl : UserRepo {

    private val auth = FirebaseAuth.getInstance()

    override fun signUp(
        name: String,
        email: String,
        password: String,
        role: String,
        onResult: (Boolean, String) -> Unit
    ) {
        auth.createUserWithEmailAndPassword(email, password)
            .addOnSuccessListener { result ->
                val uid = result.user?.uid ?: ""
                val userData = mapOf(
                    "uid" to uid,
                    "name" to name,
                    "email" to email,
                    "role" to role
                )

                FirebaseDatabase.getInstance().getReference("users")
                    .child(uid)
                    .setValue(userData)
                    .addOnSuccessListener { onResult(true, "Signup Successful") }
                    .addOnFailureListener {
                        onResult(false, it.message ?: "Failed to save user")
                    }
            }
            .addOnFailureListener {
                onResult(false, it.message ?: "Signup Failed")
            }
    }

    override fun login(
        email: String,
        password: String,
        onResult: (Boolean, String) -> Unit
    ) {
        auth.signInWithEmailAndPassword(email, password)
            .addOnSuccessListener { onResult(true, "Login Successful") }
            .addOnFailureListener { onResult(false, it.message ?: "Login Failed") }
    }
}