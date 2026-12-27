package com.example.lockin_safalta.viewmodel

import androidx.lifecycle.ViewModel
import com.example.lockin_safalta.repo.UserRepoImpl

class UserViewModel : ViewModel() {

    private val repo = UserRepoImpl()

    fun signUp(
        name: String,
        email: String,
        password: String,
        role: String,
        onResult: (Boolean, String) -> Unit
    ) {
        repo.signUp(name, email, password, role, onResult)
    }

    fun login(
        email: String,
        password: String,
        onResult: (Boolean, String, String?) -> Unit
    ) {
        repo.login(email, password, onResult)
    }
}