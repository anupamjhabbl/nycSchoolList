package com.example.lifeminetechcityapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.navigation
import com.example.lifeminetechcityapp.common.Constants
import com.example.lifeminetechcityapp.features.school.composables.SchoolDetailScreen
import com.example.lifeminetechcityapp.features.school.composables.SchoolListScreen
import com.example.lifeminetechcityapp.features.school.viewModels.SchoolViewModel
import org.koin.androidx.compose.koinViewModel

/**
 * Defines the main navigation structure for the application using Jetpack Compose Navigation.
 * This composable sets up the [NavHost] and configures the navigation graph,
 * including nested graphs for different features.
 */
@Composable
fun AppNavigationComposable() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppNavigationScreen.SchoolFeatureGraph.route
    ) {
        // School feature navigation graph
        navigation(
            startDestination = AppNavigationScreen.SchoolListScreen.route,
            route = AppNavigationScreen.SchoolFeatureGraph.route
        ) {
            /**
             * Defines the composable for the School List screen.
             */
            composable(AppNavigationScreen.SchoolListScreen.route) { navBackStackEntry ->
                // Obtain the parent back stack entry to scope the ViewModel to the navigation graph
                val parentEntry = remember(navBackStackEntry) {
                    navController.getBackStackEntry(AppNavigationScreen.SchoolFeatureGraph.route)
                }
                val viewModel: SchoolViewModel = koinViewModel(viewModelStoreOwner = parentEntry)
                SchoolListScreen(viewModel) { schoolDbn ->
                    navController.navigate(AppNavigationScreen.SchoolDetailScreen.createRoute(schoolDbn))
                }
            }

            /**
             * Defines the composable for the School Detail screen.
             */
            composable(
                AppNavigationScreen.SchoolDetailScreen.route,
                arguments = listOf(navArgument(Constants.NavigationArgs.SCHOOL_DBN) {
                    type = NavType.StringType
                })
            ) { navBackStackEntry ->
                // Obtain the parent back stack entry to scope the ViewModel to the navigation graph
                val parentEntry = remember(navBackStackEntry) {
                    navController.getBackStackEntry(AppNavigationScreen.SchoolFeatureGraph.route)
                }
                val schoolDbn = navBackStackEntry.arguments?.getString(Constants.NavigationArgs.SCHOOL_DBN)
                val viewModel: SchoolViewModel = koinViewModel(viewModelStoreOwner = parentEntry)
                SchoolDetailScreen(
                    schoolDbn,
                    viewModel,
                    onBackClick = { navController.popBackStack() }
                )
            }
        }

        // Add other top-level destinations or feature navigation graphs here
    }
}
