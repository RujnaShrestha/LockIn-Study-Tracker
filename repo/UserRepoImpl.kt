package com.example.lockin_apekshya.repo

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.example.lockin_apekshya.model.UserModel

class UserRepoImpl : UserRepo {
    private val auth = FirebaseAuth.getInstance()
    private val ref = FirebaseDatabase.getInstance().getReference("users")

    override fun login(email: String, password: String, callback: (Boolean, String) -> Unit) {
        auth.signInWithEmailAndPassword(email, password).addOnCompleteListener {
            if (it.isSuccessful) callback(true, "Login successfully")
            else callback(false, "${it.exception?.message}")
        }
    }

    override fun register(email: String, password: String, callback: (Boolean, String, String) -> Unit) {
        auth.createUserWithEmailAndPassword(email, password).addOnCompleteListener {
            if (it.isSuccessful) callback(true, "Registered", auth.currentUser!!.uid)
            else callback(false, it.exception?.message ?: "Registration failed", "")
        }
    }

    override fun addUserToDatabase(id: String, model: UserModel, callback: (Boolean, String) -> Unit) {
        ref.child(id).setValue(model).addOnCompleteListener {
            callback(it.isSuccessful, it.exception?.message ?: "Saved")
        }
    }

    override fun forgetPassword(email: String, callback: (Boolean, String) -> Unit) {
        auth.sendPasswordResetEmail(email).addOnCompleteListener {
            callback(it.isSuccessful, it.exception?.message ?: "If an account exists, a reset link was sent to $email")
        }
    }

    override fun getUserById(id: String, callback: (Boolean, String, UserModel?) -> Unit) {
        ref.child(id).addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (snapshot.exists()) {
                    val user = snapshot.getValue(UserModel::class.java)
                    callback(true, "data fetched", user)
                }
            }

            override fun onCancelled(error: DatabaseError) {
                callback(false, error.message, null)
            }
        })
    }

    override fun getAllUser(callback: (Boolean, String, List<UserModel>?) -> Unit) {
        ref.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (snapshot.exists()) {
                    val allUsers = mutableListOf<UserModel>()
                    for (data in snapshot.children) {
                        val user = data.getValue(UserModel::class.java)
                        if (user != null) allUsers.add(user)
                    }
                    callback(true, "fetched", allUsers)
                }
            }

            override fun onCancelled(error: DatabaseError) {
                callback(false, error.message, null)
            }
        })
    }

    override fun editProfile(userId: String, model: UserModel, callback: (Boolean, String) -> Unit) {
        ref.child(userId).updateChildren(model.toMap()).addOnCompleteListener {
            if (it.isSuccessful) callback(true, "Profile updated")
            else callback(false, "${it.exception?.message}")
        }
    }

    override fun logout(callback: (Boolean, String) -> Unit) {
        auth.signOut()
        callback(true, "logout successful")
    }
}
package com.example.lockin_safalta.repo

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class UserRepoImpl : UserRepo {

    private val auth = FirebaseAuth.getInstance()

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
                    "role" to role
                )

                FirebaseDatabase.getInstance().getReference("users")
                    .child(uid)
                    .setValue(userData)
                    .addOnSuccessListener { onResult(true, "Signup Successful") }
                    .addOnFailureListener {
                        onResult(false, it.message ?: "Failed to save user")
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
                FirebaseDatabase.getInstance().getReference("users")
                    .child(uid)
                    .child("role")
                    .get()
                    .addOnSuccessListener { snap ->
                        val role = snap.getValue(String::class.java) ?: "user"
                        onResult(true, "Login Successful", role)
                    }
                    .addOnFailureListener {
                        onResult(false, it.message ?: "Could not load role", null)
                    }
            }
            .addOnFailureListener {
                onResult(false, it.message ?: "Login Failed", null)
            }
    }
}
