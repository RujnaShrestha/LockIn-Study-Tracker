package com.example.lockin_safalta.model

data class MotivationModel(
    val id: String = "",
    val message: String = "",
    val category: String = "",
    val isActive: Boolean = false,
    val scheduledDate: String = "",
    val createdAt: Long = 0L
)