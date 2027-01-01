package com.example.lockin_apekshya.repo

import com.example.lockin_apekshya.model.UserModel

interface UserRepo {
    fun login(email: String, password: String, callback: (Boolean, String) -> Unit)
    fun register(email: String, password: String, callback: (Boolean, String, String) -> Unit)
    fun addUserToDatabase(id: String, model: UserModel, callback: (Boolean, String) -> Unit)
    fun editProfile(userId: String, model: UserModel, callback: (Boolean, String) -> Unit)
    fun getUserById(id: String, callback: (Boolean, String, UserModel?) -> Unit)
    fun getAllUser(callback: (Boolean, String, List<UserModel>?) -> Unit)
    fun forgetPassword(email: String, callback: (Boolean, String) -> Unit)
    fun logout(callback: (Boolean, String) -> Unit)
}
package com.example.lockin_safalta.repo

interface UserRepo {

    fun signUp(
        name: String,
        email: String,
        password: String,
        role: String,
        onResult: (Boolean, String) -> Unit
    )




fun login(email: String, password: String, onResult: (Boolean, String, String?) -> Unit)}
