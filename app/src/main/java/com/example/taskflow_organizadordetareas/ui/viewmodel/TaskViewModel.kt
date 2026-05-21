package com.example.taskflow_organizadordetareas.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.taskflow_organizadordetareas.ui.model.Task
import com.example.taskflow_organizadordetareas.ui.navigation.NEW_TASK_ID
import com.example.taskflow_organizadordetareas.ui.repository.TaskRepository

class TaskViewModel : ViewModel() {
    var tasks by mutableStateOf(listOf<Task>())
        private set

    var id by mutableStateOf("")
        private set
    var title by mutableStateOf("")
        private set
    var completed by mutableStateOf(false)
        private set

    private var editingTaskId: Int? = null

    init {
        refreshTasks()
    }

    fun onIdChange(newId: String) {
        id = newId
    }

    fun onTitleChange(newTitle: String) {
        title = newTitle
    }

    fun onCompletedChange(newCompleted: Boolean) {
        completed = newCompleted
    }

    fun isNewTask(taskId: Int?): Boolean =
        taskId == null || taskId == NEW_TASK_ID

    fun refreshTasks() {
        tasks = TaskRepository.getTasks()
    }

    fun loadTask(taskId: Int?) {
        if (isNewTask(taskId)) {
            editingTaskId = null
            clearForm()
            id = TaskRepository.getNextAvailableId().toString()
            return
        }
        val task = TaskRepository.getTaskId(taskId!!)
        if (task != null) {
            editingTaskId = task.id
            id = task.id.toString()
            title = task.title
            completed = task.completed
        } else {
            editingTaskId = null
            clearForm()
        }
    }

    fun saveTask(): Boolean {
        val taskId = id.toIntOrNull() ?: return false
        if (title.isBlank()) return false

        val task = Task(taskId, title.trim(), completed)

        if (editingTaskId == null) {
            if (TaskRepository.getTaskId(taskId) != null) return false
            TaskRepository.addTask(task)
        } else {
            TaskRepository.updateTask(task)
        }

        refreshTasks()
        return true
    }

    fun deleteTask(taskId: Int) {
        TaskRepository.removeTask(taskId)
        refreshTasks()
    }

    fun setTaskCompleted(taskId: Int, isCompleted: Boolean) {
        TaskRepository.setCompleted(taskId, isCompleted)
        refreshTasks()
    }

    fun clearForm() {
        id = ""
        title = ""
        completed = false
        editingTaskId = null
    }
}
