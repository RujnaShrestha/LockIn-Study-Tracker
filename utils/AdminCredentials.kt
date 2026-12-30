package com.example.lockin_safalta.utils

object AdminCredentials {
    const val EMAIL = "admin@lockin.com"
    const val PASSWORD = "demo-admin-123"

    fun matches(email: String, password: String): Boolean =
        email.trim().equals(EMAIL, ignoreCase = true) && password == PASSWORD
}