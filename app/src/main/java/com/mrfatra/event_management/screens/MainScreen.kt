package com.mrfatra.event_management.screens

import android.app.Activity
import android.os.Build
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.mrfatra.event_management.components.AuthMiddleware
import com.mrfatra.event_management.components.BottomNavigationBar
import com.mrfatra.event_management.routes.AppNavGraph
import com.mrfatra.event_management.routes.Route
import com.mrfatra.event_management.store.TokenDataStore
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MainScreen() {
    val context = LocalContext.current
    val activity = context as? Activity
    val scope = rememberCoroutineScope()

    var backPressedOnce by remember { mutableStateOf(false) }
    val tokenDataStore = remember { TokenDataStore(context) }

    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Daftar rute yang menampilkan Bottom Bar
    val bottomBarRoutes = setOf(
        Route.HOME,
        Route.EXPLORE,
        Route.PROFILE,
        Route.TICKET
    )

    BackHandler {
        if (backPressedOnce) {
            activity?.finish()
        } else {
            backPressedOnce = true
            Toast.makeText(context, "Tekan kembali sekali lagi untuk keluar", Toast.LENGTH_SHORT).show()

            scope.launch {
                delay(2000)
                backPressedOnce = false
            }
        }
    }

    // AuthMiddleware membungkus seluruh konten navigasi
    AuthMiddleware(navController = navController, tokenDataStore = tokenDataStore) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            bottomBar = {
                // Tampilkan Bottom Bar hanya pada rute tertentu
                if (currentRoute in bottomBarRoutes) {
                    BottomNavigationBar(navController = navController)
                }
            }
        ) { innerPadding ->
            AppNavGraph(
                navController = navController,
                modifier = Modifier.padding(innerPadding),
                // Home sebagai start destination karena Home adalah halaman publik
                startDestination = Route.HOME
            )
        }
    }
}
