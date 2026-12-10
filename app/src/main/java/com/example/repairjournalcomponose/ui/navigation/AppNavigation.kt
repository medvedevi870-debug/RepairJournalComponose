package com.example.repairjournalcomponose.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.repairjournalcomponose.ui.screens.*
import com.example.repairjournalcomponose.viewmodel.TicketViewModel

@Composable
fun AppNavigation(viewModel: TicketViewModel) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "list") {
        composable("list") { ListScreen(navController, viewModel) }
        composable("form") { FormScreen(navController, viewModel) }
        composable("detail/{id}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")?.toLongOrNull()
            DetailScreen(navController, id, viewModel)
        }
        composable("filters") { FilterScreen(navController, viewModel) }
    }
}