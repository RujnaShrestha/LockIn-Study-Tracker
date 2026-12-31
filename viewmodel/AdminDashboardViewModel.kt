package com.example.lockin_safalta.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.lockin_safalta.model.AdminDashboardModel
import com.example.lockin_safalta.repo.AdminDashboardRepo
import com.example.lockin_safalta.repo.AdminDashboardRepoImpl

class AdminDashboardViewModel : ViewModel() {

    private val repository: AdminDashboardRepo = AdminDashboardRepoImpl()

    var dashboardData by mutableStateOf<AdminDashboardModel?>(null)
        private set

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf("")
        private set

    fun loadDashboard() {
        isLoading = true
        errorMessage = ""

        repository.getAdminDashboard { success, message, data ->
            isLoading = false

            if (success) {
                dashboardData = data
            } else {
                dashboardData = null
                errorMessage = message
            }
        }
    }
}