package com.example.lockinsoniya.repo

import com.google.firebase.auth.FirebaseAuth


object UserSession {
    fun withUser(onError: (String) -> Unit, action: (String) -> Unit) {
        val auth = FirebaseAuth.getInstance()
        val user = auth.currentUser
        if (user != null) {
            action(user.uid)
            return
        }
        auth.signInAnonymously()
            .addOnSuccessListener { result -> result.user?.let { action(it.uid) } }
            .addOnFailureListener { onError(it.message ?: "Sign in failed") }
    }
}