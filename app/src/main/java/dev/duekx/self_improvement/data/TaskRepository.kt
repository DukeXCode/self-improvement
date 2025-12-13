package dev.duekx.self_improvement.data

interface TaskRepository {
    fun getAllTasks(): List<Task>
    fun getTaskById(id: String): Task?
    fun completeTask(taskId: String): Task
    fun addTask(task: Task)
}
