package com.mrfatra.event_management.routes

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.mrfatra.event_management.screens.AuthScreen
import com.mrfatra.event_management.screens.EventDetailScreen
import com.mrfatra.event_management.screens.ExploreScreen
import com.mrfatra.event_management.screens.HomeScreen
import com.mrfatra.event_management.screens.ProfileScreen
import com.mrfatra.event_management.screens.TicketScreen

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AppNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    startDestination: String
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {

        composable(
            route = Route.HOME,
            enterTransition = { enterSlide() },
            exitTransition = { exitSlide() },
            popEnterTransition = { popEnterSlide() },
            popExitTransition = { popExitSlide() }
        ) {
            HomeScreen(navController)
        }

        composable(
            route = Route.EXPLORE,
            enterTransition = { enterSlide() },
            exitTransition = { exitSlide() },
            popEnterTransition = { popEnterSlide() },
            popExitTransition = { popExitSlide() }
        ) {
            ExploreScreen(navController)
        }

        composable(
            route = Route.EVENT_DETAIL_WITH_ID,
            arguments = listOf(navArgument("id") { type = NavType.StringType }),
            enterTransition = { enterSlide() },
            exitTransition = { exitSlide() },
            popEnterTransition = { popEnterSlide() },
            popExitTransition = { popExitSlide() }
        ) { backStackEntry ->
            val eventId = backStackEntry.arguments?.getString("id")
            if (eventId != null) {
                EventDetailScreen(eventId, navController)
            } else {
                navController.popBackStack()
            }
        }

        composable(
            route = Route.TICKET,
            enterTransition = { enterSlide() },
            exitTransition = { exitSlide() },
            popEnterTransition = { popEnterSlide() },
            popExitTransition = { popExitSlide() }
        ) {
            TicketScreen(navController)
        }

        composable(
            route = Route.PROFILE,
            enterTransition = { enterSlide() },
            exitTransition = { exitSlide() },
            popEnterTransition = { popEnterSlide() },
            popExitTransition = { popExitSlide() }
        ) {
            ProfileScreen(navController)
        }

        composable(
            route = Route.LOGIN,
            enterTransition = { enterSlide() },
            exitTransition = { exitSlide() },
            popEnterTransition = { popEnterSlide() },
            popExitTransition = { popExitSlide() }
        ) {
            AuthScreen(navController)
        }
    }
}