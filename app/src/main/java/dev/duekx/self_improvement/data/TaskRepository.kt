package dev.duekx.self_improvement.data

interface TaskRepository {
    suspend fun getAllTasks(): List<Task>
    suspend fun getTaskById(id: String): Task?
    suspend fun completeTask(taskId: String): User
    suspend fun addTask(task: Task)
}
