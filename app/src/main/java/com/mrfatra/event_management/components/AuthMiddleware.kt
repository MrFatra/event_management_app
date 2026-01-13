package com.mrfatra.event_management.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.mrfatra.event_management.routes.Route
import com.mrfatra.event_management.stores.TokenDataStore

/**
 * AuthMiddleware handles route protection.
 * 
 * Public screens: HomeScreen, ExploreScreen, EventDetailScreen, Login, Register
 * Protected screens: TicketScreen, ProfileScreen, etc.
 */
@Composable
fun AuthMiddleware(
    navController: NavController,
    tokenDataStore: TokenDataStore,
    content: @Composable () -> Unit
) {
    val token by tokenDataStore.token.collectAsState(initial = "LOADING")
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // List of routes that don't require authentication
    val publicRoutes = listOf(
        Route.HOME,
        Route.EXPLORE,
        Route.EVENT_DETAIL_WITH_ID,
        Route.LOGIN,
        Route.REGISTER
    )

    val isPublicRoute = currentRoute in publicRoutes

    LaunchedEffect(token, currentRoute) {
        // If token is null (not logged in) and current route is not public, redirect to Login
        if (token == null && !isPublicRoute && currentRoute != null) {
            navController.navigate(Route.LOGIN) {
                popUpTo(navController.graph.startDestinationId) {
                    saveState = true
                }
                launchSingleTop = true
                restoreState = true
            }
        }
    }

    // Wait for the token state to be determined before rendering content to avoid flickering
    if (token != "LOADING") {
        content()
    }
}
