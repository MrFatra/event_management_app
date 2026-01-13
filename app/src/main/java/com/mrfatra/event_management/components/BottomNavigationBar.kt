package com.mrfatra.event_management.components

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.mrfatra.event_management.R
import com.mrfatra.event_management.components.core.BaseText
import com.mrfatra.event_management.routes.Route
import com.mrfatra.event_management.ui.themes.Dimens
import com.mrfatra.event_management.ui.themes.Event_ManagementTheme
import com.mrfatra.event_management.ui.themes.primary
import com.mrfatra.event_management.ui.themes.surface
import com.mrfatra.event_management.ui.themes.text

data class BottomNavItem(
    val title: String,
    val icon: Int,
    val route: String
)

@Composable
fun BottomNavigationBar(navController: NavController) {
    val bottomNavItems = listOf<BottomNavItem>(
        BottomNavItem("Beranda", R.drawable.ic_home, Route.HOME),
        BottomNavItem("Eksplor", R.drawable.ic_compass, Route.EXPLORE),
        BottomNavItem("Tiket", R.drawable.ic_ticket, Route.TICKET),
        BottomNavItem("Profil", R.drawable.ic_profile, Route.PROFILE),
    )

    Event_ManagementTheme {
        NavigationBar(containerColor = surface) {
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentRoute = navBackStackEntry?.destination?.route

            bottomNavItems.forEach { item ->
                NavigationBarItem(
                    icon = {
                        Icon(
                            painter = painterResource(id = item.icon),
                            contentDescription = item.title,
                            modifier = Modifier.size(Dimens.iconRegularSize)
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        indicatorColor = Color.Transparent,
                        selectedIconColor = primary,
                        unselectedIconColor = text
                    ),
                    label = { BaseText(text = item.title, color = if (currentRoute == item.route) primary else text) },
                    selected = currentRoute == item.route,
                    onClick = {
                        navController.navigate(item.route) {
                            popUpTo(navController.graph.startDestinationId) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    }
}