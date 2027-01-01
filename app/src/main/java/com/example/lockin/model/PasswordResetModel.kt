package com.example.lockinkashyabi.model

data class PasswordResetModel(
    val email: String = "",
    val sent: Boolean = false
)
