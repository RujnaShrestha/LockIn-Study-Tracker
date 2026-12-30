package com.example.lockin_safalta.repo

import com.example.lockin_safalta.model.UserModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class UserRepoImpl : UserRepo {

    private val auth = FirebaseAuth.getInstance()
    private val usersRef = FirebaseDatabase.getInstance()
        .getReference("users")


    override fun signUp(
        name: String,
        email: String,
        password: String,
        role: String,
        onResult: (Boolean, String) -> Unit
    ) {
        auth.createUserWithEmailAndPassword(email, password)
            .addOnSuccessListener { result ->

                val uid = result.user?.uid ?: ""

                val userData = mapOf(
                    "uid" to uid,
                    "name" to name,
                    "email" to email,
                    "role" to "user",
                    "blocked" to false,
                    "hours" to 0
                )

                usersRef.child(uid)
                    .setValue(userData)
                    .addOnSuccessListener {
                        onResult(true, "Signup Successful")
                    }
                    .addOnFailureListener {
                        onResult(
                            false,
                            it.message ?: "Failed to save user"
                        )
                    }
            }
            .addOnFailureListener {
                onResult(false, it.message ?: "Signup Failed")
            }
    }


    override fun login(
        email: String,
        password: String,
        onResult: (Boolean, String, String?) -> Unit
    ) {
        auth.signInWithEmailAndPassword(email, password)
            .addOnSuccessListener { result ->

                val uid = result.user?.uid

                if (uid == null) {
                    onResult(false, "Login Failed", null)
                    return@addOnSuccessListener
                }

                usersRef.child(uid)
                    .get()
                    .addOnSuccessListener { snapshot ->

                        if (!snapshot.exists()) {
                            auth.signOut()
                            onResult(false, "User record not found", null)
                            return@addOnSuccessListener
                        }

                        val blocked = snapshot.child("blocked")
                            .getValue(Boolean::class.java) ?: false

                        if (blocked) {
                            auth.signOut()
                            onResult(false, "Your account is blocked", null)
                            return@addOnSuccessListener
                        }

                        val role = snapshot.child("role")
                            .getValue(String::class.java) ?: "user"

                        onResult(true, "Login Successful", role)
                    }
                    .addOnFailureListener {
                        auth.signOut()
                        onResult(
                            false,
                            it.message ?: "Could not load user",
                            null
                        )
                    }
            }
            .addOnFailureListener {
                onResult(false, it.message ?: "Login Failed", null)
            }
    }


    override fun getAllUsers(
        onResult: (List<UserModel>) -> Unit
    ) {
        usersRef.get()
            .addOnSuccessListener { snapshot ->

                val users = mutableListOf<UserModel>()

                for (child in snapshot.children) {
                    val user = child.getValue(UserModel::class.java)

                    if (user != null) {
                        users.add(
                            user.copy(
                                uid = child.key ?: user.uid
                            )
                        )
                    }
                }

                onResult(users)
            }
            .addOnFailureListener {
                onResult(emptyList())
            }
    }

    override fun updateUserBlockStatus(
        uid: String,
        blocked: Boolean,
        onResult: (Boolean, String) -> Unit
    ) {
        usersRef.child(uid)
            .child("blocked")
            .setValue(blocked)
            .addOnSuccessListener {
                onResult(
                    true,
                    if (blocked) "User blocked successfully"
                    else "User unblocked successfully"
                )
            }
            .addOnFailureListener {
                onResult(
                    false,
                    it.message ?: "Failed to update user status"
                )
            }
    }


    override fun deleteUser(
        uid: String,
        onResult: (Boolean, String) -> Unit
    ) {
        usersRef.child(uid)
            .removeValue()
            .addOnSuccessListener {
                onResult(true, "User record deleted successfully")
            }
            .addOnFailureListener {
                onResult(
                    false,
                    it.message ?: "Failed to delete user"
                )
            }
    }
}