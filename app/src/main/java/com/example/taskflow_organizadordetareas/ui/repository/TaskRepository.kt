package com.example.taskflow_organizadordetareas.ui.repository

import com.example.taskflow_organizadordetareas.ui.model.Task

object TaskRepository {
    private val tasks = mutableListOf(
        Task(1, "Task 1", false),
        Task(2, "Task 2", false),
        Task(3, "Task 3", false),
        Task(4, "Task 4", false),
        Task(5, "Task 5", false)
    )

    fun getTasks(): List<Task> = tasks.toList()

    fun addTask(task: Task) {
        tasks.add(task)
    }

    fun getTaskId(id: Int): Task? = tasks.find { it.id == id }

    fun updateTask(task: Task) {
        val index = tasks.indexOfFirst { it.id == task.id }
        if (index != -1) {
            tasks[index] = task
        }
    }

    fun removeTask(id: Int) {
        tasks.removeAll { it.id == id }
    }

    fun setCompleted(id: Int, completed: Boolean) {
        val index = tasks.indexOfFirst { it.id == id }
        if (index != -1) {
            tasks[index] = tasks[index].copy(completed = completed)
        }
    }

    fun getNextAvailableId(): Int {
        var candidate = 1
        val usedIds = tasks.map { it.id }.toSet()
        while (usedIds.contains(candidate)) {
            candidate++
        }
        return candidate
    }
}
