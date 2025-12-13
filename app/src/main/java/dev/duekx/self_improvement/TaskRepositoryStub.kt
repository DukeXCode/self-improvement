package dev.duekx.self_improvement

import dev.duekx.self_improvement.data.Task
import dev.duekx.self_improvement.data.TaskRepository

class TaskRepositoryStub : TaskRepository {
    private val tasks = mutableListOf(
        Task(
            id = "task1",
            title = "Morning Meditation",
            xpReward = 15,
            isCompleted = true,
        ),
        Task(
            id = "task2",
            title = "Read for 30 minutes",
            xpReward = 25,
            isCompleted = true,
        ),
        Task(
            id = "task3",
            title = "Workout",
            xpReward = 40,
            isCompleted = false,
        ),
        Task(
            id = "task4",
            title = "Practice Gratitude",
            xpReward = 10,
            isCompleted = false,
        )
    )

    override fun getAllTasks(): List<Task> {
        return tasks
    }

    override fun getTaskById(id: String): Task? {
        return getAllTasks().firstOrNull { it.id == id }
    }

    override fun completeTask(taskId: String): Task {
        val i = tasks.indexOfFirst { it.id == taskId }
        if (i == -1) {
            throw IllegalArgumentException("Task with id $taskId not found!")
        }
        val tempTask = tasks[i]
        tempTask.isCompleted = true
        tasks[i] = tempTask
        return tasks[i]
    }

    override fun addTask(task: Task) {
        TODO("Not yet implemented")
    }
}