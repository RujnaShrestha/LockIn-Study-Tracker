package com.example.lockin_safalta.model

data class UserModel(
    val uid: String = "",
    val name: String = "",
    val email: String = "",
    val role: String = "user",
    val blocked: Boolean = false,
    val hours: Int = 0
)