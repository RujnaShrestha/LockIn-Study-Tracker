package com.example.lockin_safalta.repo

import com.example.lockin_safalta.model.AdminDashboardModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class AdminDashboardRepoImpl : AdminDashboardRepo {

    private val auth = FirebaseAuth.getInstance()

    private val usersRef = FirebaseDatabase.getInstance()
        .getReference("users")

    override fun getAdminDashboard(
        onResult: (Boolean, String, AdminDashboardModel?) -> Unit
    ) {
        val uid = auth.currentUser?.uid

        if (uid == null) {
            onResult(false, "Admin not logged in", null)
            return
        }

        usersRef.child(uid).child("role").get()
            .addOnSuccessListener { roleSnapshot ->

                val role = roleSnapshot.getValue(String::class.java)

                if (role != "admin") {
                    onResult(false, "Access denied: Admin only", null)
                    return@addOnSuccessListener
                }

                usersRef.get()
                    .addOnSuccessListener { snapshot ->

                        var totalUsers = 0
                        var totalStudyHours = 0

                        for (userSnapshot in snapshot.children) {

                            val userRole = userSnapshot.child("role")
                                .getValue(String::class.java) ?: "user"

                            if (userRole == "user") {
                                totalUsers++

                                val hours = userSnapshot.child("hours")
                                    .getValue(Int::class.java) ?: 0

                                totalStudyHours += hours
                            }
                        }

                        val dashboard = AdminDashboardModel(
                            totalStudyHours = totalStudyHours,
                            totalUsers = totalUsers,
                            activeToday = 0
                        )

                        onResult(
                            true,
                            "Admin dashboard loaded successfully",
                            dashboard
                        )
                    }
                    .addOnFailureListener {
                        onResult(
                            false,
                            it.message ?: "Failed to load dashboard",
                            null
                        )
                    }
            }
            .addOnFailureListener {
                onResult(
                    false,
                    it.message ?: "Failed to verify admin",
                    null
                )
            }
    }
}