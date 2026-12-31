package com.example.lockin_safalta.repo

import com.example.lockin_safalta.model.AdminDashboardModel

interface AdminDashboardRepo {

    fun getAdminDashboard(
        onResult: (Boolean, String, AdminDashboardModel?) -> Unit
    )
}