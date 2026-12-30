package com.example.lockin_safalta.repo

import com.example.lockin_safalta.model.UserModel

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
        onResult: (Boolean, String, String?) -> Unit
    )


    fun getAllUsers(
        onResult: (List<UserModel>) -> Unit
    )

    fun updateUserBlockStatus(
        uid: String,
        blocked: Boolean,
        onResult: (Boolean, String) -> Unit
    )


    fun deleteUser(
        uid: String,
        onResult: (Boolean, String) -> Unit
    )
}