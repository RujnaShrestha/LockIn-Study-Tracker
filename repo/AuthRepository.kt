package com.example.lockinkashyabi.repo

import android.util.Patterns
import com.google.firebase.FirebaseNetworkException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.tasks.await

class AuthRepository(
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
) {

    /** Returns an error message, or null if the email is valid. */
    fun validateEmail(email: String): String? = when {
        email.isBlank() -> "Email is required"
        !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> "Enter a valid email address"
        else -> null
    }

    /**
     * Sends a Firebase password-reset email.
     * An unknown account is reported as success so the screen never reveals
     * which emails are registered.
     */
    suspend fun sendPasswordReset(email: String): Result<Unit> = try {
        auth.sendPasswordResetEmail(email).await()
        Result.success(Unit)
    } catch (e: CancellationException) {
        throw e
    } catch (e: FirebaseAuthInvalidUserException) {
        Result.success(Unit)
    } catch (e: FirebaseNetworkException) {
        Result.failure(Exception("No internet connection. Please try again."))
    } catch (e: Exception) {
        Result.failure(Exception(e.localizedMessage ?: "Something went wrong. Please try again."))
    }
}
