package dev.duekx.self_improvement.data

data class Task(
    val id: String,
    val title: String,
    val xpReward: Int,
    var isCompleted: Boolean = false,
)
