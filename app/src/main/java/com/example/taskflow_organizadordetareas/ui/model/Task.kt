package com.example.taskflow_organizadordetareas.ui.model

data class Task(
    val id : Int,
    val title : String,
    val completed : Boolean = false
)