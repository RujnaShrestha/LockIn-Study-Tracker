package com.example.lockinsoniya.model

data class TodoItem(
    val id: String = "",
    val title: String = "",
    val due: String = "",
    val colorIndex: Int = 0,
    val done: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val completedAt: Long = 0L
)