package com.example.lockin_safalta.repo

interface UserRepo {

    fun signUp(
        name: String,
        email: String,
        password: String,
        role: String,
        onResult: (Boolean, String) -> Unit
    )

    fun login(
        email: String,
        password: String,
        onResult: (Boolean, String) -> Unit
    )
}