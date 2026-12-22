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
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.suyziss.network.R
import com.suyziss.network.feature.dashboard.DashboardScreen
import com.suyziss.network.feature.dashboard.DashboardViewModel
import com.suyziss.network.feature.network.NetworkScreen
import com.suyziss.network.feature.simple.SimpleScreen

private data class Destination(val route: String, val label: String, val icon: androidx.compose.ui.graphics.vector.ImageVector)

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val backStack by navController.currentBackStackEntryAsState()
    val currentRoute = backStack?.destination?.route
    val destinations = listOf(
        Destination("home", stringResource(R.string.nav_home), Icons.Default.Home),
        Destination("test", stringResource(R.string.nav_test), Icons.Default.Speed),
        Destination("network", stringResource(R.string.nav_network), Icons.Default.NetworkCheck),
        Destination("statistics", stringResource(R.string.nav_statistics), Icons.Default.QueryStats),
        Destination("settings", stringResource(R.string.nav_settings), Icons.Default.Settings)
    )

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
                SimpleScreen(stringResource(R.string.speed_test_title), stringResource(R.string.speed_test_status), padding)
            }
            composable("network") {
                val viewModel: DashboardViewModel = hiltViewModel()
                val network by viewModel.network.collectAsStateWithLifecycle()
                NetworkScreen(network, padding)
            }
            composable("statistics") {
                SimpleScreen(stringResource(R.string.statistics_title), stringResource(R.string.statistics_status), padding)
            }
            composable("settings") {
                SimpleScreen(stringResource(R.string.settings_title), stringResource(R.string.settings_status), padding)
            }
        }
    }
}
