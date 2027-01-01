package com.example.lockinkashyabi.model

data class ReminderModel(
    val id: String = "",
    val title: String = "",
    val schedule: String = "",
    val enabled: Boolean = true,
    val iconType: String = "Schedule",
    val tintColorHex: String = ""
)
