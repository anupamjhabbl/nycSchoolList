package com.example.lifeminetechcityapp.navigation

import com.example.lifeminetechcityapp.common.Constants

/**
 * Defines the navigation routes and screens used within the application.
 * Each object represents a distinct navigation destination or a nested navigation graph.
 * @param route The navigation route string associated with the screen or graph.
 */
sealed class AppNavigationScreen(
    val route: String
) {

    // Represents the nested navigation graph for the School feature.
    object SchoolFeatureGraph : AppNavigationScreen(Constants.NavigationRoutes.SCHOOL_FEATURE_GRAPH)

    //Represents the School List screen, displaying a list of schools.
    object SchoolListScreen : AppNavigationScreen(Constants.NavigationRoutes.SCHOOL_LIST_SCREEN)

    // Represents the School Detail screen, displaying details for a specific school.
    object SchoolDetailScreen : AppNavigationScreen("${Constants.NavigationRoutes.SCHOOL_DETAIL_SCREEN}/{${Constants.NavigationArgs.SCHOOL_DBN}}") {
        fun createRoute(schoolDbn: String) = "${Constants.NavigationRoutes.SCHOOL_DETAIL_SCREEN}/$schoolDbn"
    }
}
