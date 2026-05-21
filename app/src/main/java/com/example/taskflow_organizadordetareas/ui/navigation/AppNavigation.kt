package com.example.taskflow_organizadordetareas.ui.navigation

import androidx.activity.ComponentActivity
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.taskflow_organizadordetareas.ui.screen.TaskDetailScreen
import com.example.taskflow_organizadordetareas.ui.screen.TaskListScreen
import com.example.taskflow_organizadordetareas.ui.viewmodel.TaskViewModel

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val activity = LocalContext.current as ComponentActivity
    val sharedViewModel: TaskViewModel = viewModel(activity)

    NavHost(
        navController = navController,
        startDestination = TaskList,
        modifier = modifier
    ) {
        composable<TaskList> {
            TaskListScreen(
                navController = navController,
                viewModel = sharedViewModel
            )
        }
        composable<TaskDetail> { backStackEntry ->
            val route = backStackEntry.toRoute<TaskDetail>()
            TaskDetailScreen(
                navController = navController,
                taskId = route.taskId,
                viewModel = sharedViewModel
            )
        }
    }
}
