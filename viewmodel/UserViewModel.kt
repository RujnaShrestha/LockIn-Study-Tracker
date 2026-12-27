package com.example.lockin_apekshya.viewmodel

import androidx.lifecycle.ViewModel
import com.example.lockin_apekshya.model.UserModel
import com.example.lockin_apekshya.repo.UserRepo

class UserViewModel(val userRepo: UserRepo) : ViewModel() {
    fun login(email: String, password: String, callback: (Boolean, String) -> Unit) {
        userRepo.login(email, password, callback)
    }

    fun register(email: String, password: String, callback: (Boolean, String, String) -> Unit) {
        userRepo.register(email, password, callback)
    }

    fun addUserToDatabase(id: String, model: UserModel, callback: (Boolean, String) -> Unit) {
        userRepo.addUserToDatabase(id, model, callback)
    }

    fun editProfile(userId: String, model: UserModel, callback: (Boolean, String) -> Unit) {
        userRepo.editProfile(userId, model, callback)
    }

    fun getUserById(id: String, callback: (Boolean, String, UserModel?) -> Unit) {
        userRepo.getUserById(id, callback)
    }

    fun getAllUser(callback: (Boolean, String, List<UserModel>?) -> Unit) {
        userRepo.getAllUser(callback)
    }

    fun forgetPassword(email: String, callback: (Boolean, String) -> Unit) {
        userRepo.forgetPassword(email, callback)
    }

    fun logout(callback: (Boolean, String) -> Unit) {
        userRepo.logout(callback)
    }

}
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
