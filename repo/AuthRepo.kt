package com.example.lockinkashyabi.repo

interface AuthRepo {
    suspend fun sendPasswordReset(email: String): Result<Unit>
}
