package dev.duekx.self_improvement.data

data class Task(
    val id: String,
    val title: String,
    val xpReward: Int,
    val isCompleted: Boolean = false,
)
