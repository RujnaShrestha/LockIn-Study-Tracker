package com.example.lockinkashyabi.repo

import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.tasks.await

class AuthRepoImpl(
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
) : AuthRepo {
    override suspend fun sendPasswordReset(email: String): Result<Unit> = try {
        auth.sendPasswordResetEmail(email.trim()).await()
        Result.success(Unit)
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Result.success(Unit)
    }
}
