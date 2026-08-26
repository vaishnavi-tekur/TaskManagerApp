package com.example.taskmanager

data class Task(
    val id: String = java.util.UUID.randomUUID().toString(),
    val title: String,
    val description: String,
    val priority: String, // "Low", "Medium", or "High"
    var isCompleted: Boolean = false
)