package com.example.taskflow_organizadordetareas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import com.example.taskflow_organizadordetareas.ui.navigation.AppNavigation
import com.example.taskflow_organizadordetareas.ui.theme.TaskFlow_OrganizadorDeTareasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TaskFlow_OrganizadorDeTareasTheme {
                AppNavigation(modifier = Modifier.fillMaxSize())
            }
        }
    }
}
