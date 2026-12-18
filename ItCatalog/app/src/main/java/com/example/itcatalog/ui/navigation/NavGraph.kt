package com.example.itcatalog.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.itcatalog.ui.screens.DetailScreen
import com.example.itcatalog.ui.screens.ListScreen

const val ROUTE_LIST = "list"
const val ROUTE_DETAIL = "detail"
const val ARG_SPECIALTY_ID = "specialtyId"

@Composable
fun NavGraph(
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = ROUTE_LIST
    ) {
        composable(ROUTE_LIST) {
            ListScreen(
                isDarkTheme = isDarkTheme,
                onToggleTheme = onToggleTheme,
                onSpecialtyClick = { id ->
                    navController.navigate("$ROUTE_DETAIL/$id")
                }
            )
        }

        composable(
            route = "$ROUTE_DETAIL/{$ARG_SPECIALTY_ID}",
            arguments = listOf(
                navArgument(ARG_SPECIALTY_ID) { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt(ARG_SPECIALTY_ID) ?: 0
            DetailScreen(
                specialtyId = id,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
