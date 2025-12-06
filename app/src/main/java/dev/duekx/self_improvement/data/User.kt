package dev.duekx.self_improvement.data

data class User(
    val id: String,
    val username: String,
    val level: Int,
    val xp: Int,
    val completedTasks: List<String>,
)
