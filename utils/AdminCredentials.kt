package com.example.lockin_safalta

object AdminCredentials {
    const val EMAIL = "admin@lockin.com"
    const val PASSWORD = "Admin@12345"

    fun matches(email: String, password: String): Boolean =
        email.trim().equals(EMAIL, ignoreCase = true) && password == PASSWORD
}
