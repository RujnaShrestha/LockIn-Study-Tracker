package com.example.lockinkashyabi.model

data class AuthModel(
    val email: String = "",
    val sent: Boolean = false,
    val userId: String? = null
)
