package com.example.taskflow_organizadordetareas.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
object TaskList
@Serializable
data class TaskDetail(
    val taskId: Int
)

const val NEW_TASK_ID = -1