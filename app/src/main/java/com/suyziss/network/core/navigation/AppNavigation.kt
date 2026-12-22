package com.suyziss.network.core.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.NetworkCheck
import androidx.compose.material.icons.filled.QueryStats
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.suyziss.network.feature.dashboard.DashboardScreen
import com.suyziss.network.feature.dashboard.DashboardViewModel
import com.suyziss.network.feature.network.NetworkScreen
import com.suyziss.network.feature.simple.SimpleScreen

private data class Destination(val route: String, val label: String, val icon: androidx.compose.ui.graphics.vector.ImageVector)

private val destinations = listOf(
    Destination("home", "Home", Icons.Default.Home),
    Destination("test", "Test", Icons.Default.Speed),
    Destination("network", "Network", Icons.Default.NetworkCheck),
    Destination("statistics", "Statistics", Icons.Default.QueryStats),
    Destination("settings", "Settings", Icons.Default.Settings)
)

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val backStack by navController.currentBackStackEntryAsState()
    val currentRoute = backStack?.destination?.route
    Scaffold(bottomBar = {
        NavigationBar {
            destinations.forEach { destination ->
                NavigationBarItem(
                    selected = currentRoute == destination.route,
                    onClick = {
                        navController.navigate(destination.route) {
                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    icon = { Icon(destination.icon, contentDescription = destination.label) },
                    label = { Text(destination.label) }
                )
            }
        }
    }) { padding ->
        NavHost(navController = navController, startDestination = "home") {
            composable("home") {
                val viewModel: DashboardViewModel = hiltViewModel()
                val network by viewModel.network.collectAsStateWithLifecycle()
                DashboardScreen(network, padding, { navController.navigate("test") }, { navController.navigate("network") })
            }
            composable("test") {
                SimpleScreen("Speed Test", "The real measurement engine is scheduled for the Network Engine stage. No synthetic speed values are displayed.")
            }
            composable("network") {
                val viewModel: DashboardViewModel = hiltViewModel()
                val network by viewModel.network.collectAsStateWithLifecycle()
                NetworkScreen(network, padding)
            }
            composable("statistics") {
                SimpleScreen("Statistics", "Persistent test history and charts will be connected after the measurement database is implemented.")
            }
            composable("settings") {
                SimpleScreen("Settings", "Theme, language and privacy preferences will be implemented in the settings stage.")
            }
        }
    }
}
