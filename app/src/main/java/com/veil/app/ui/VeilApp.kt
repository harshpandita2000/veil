package com.veil.app.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.veil.app.ui.screens.CallsScreen
import com.veil.app.ui.screens.ChatDetailScreen
import com.veil.app.ui.screens.ChatsScreen
import com.veil.app.ui.screens.LinkingScreen
import com.veil.app.ui.screens.MediaVaultScreen
import com.veil.app.ui.screens.PrivacyScreen
import com.veil.app.ui.screens.SettingsScreen

sealed class Screen(val route: String, val title: String) {
    data object Chats : Screen("chats", "Chats")
    data object Media : Screen("media", "Media")
    data object Calls : Screen("calls", "Calls")
    data object Settings : Screen("settings", "Settings")
}

@Composable
fun VeilApp() {
    val navController = rememberNavController()
    val items = listOf(Screen.Chats, Screen.Media, Screen.Calls, Screen.Settings)

    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination
                items.forEach { screen ->
                    NavigationBarItem(
                        icon = {
                            Icon(
                                imageVector = when (screen) {
                                    Screen.Chats -> Icons.Filled.Chat
                                    Screen.Media -> Icons.Filled.PhotoLibrary
                                    Screen.Calls -> Icons.Filled.Call
                                    Screen.Settings -> Icons.Filled.Settings
                                },
                                contentDescription = screen.title
                            )
                        },
                        label = { Text(screen.title) },
                        selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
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
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Chats.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Chats.route) { ChatsScreen(navController) }
            composable(Screen.Media.route) { MediaVaultScreen() }
            composable(Screen.Calls.route) { CallsScreen() }
            composable(Screen.Settings.route) {
                SettingsScreen(onNavigate = { route -> navController.navigate(route) })
            }
            composable("privacy") { PrivacyScreen() }
            composable("link") { LinkingScreen() }
            composable("chat/{name}") { backStackEntry ->
                val name = backStackEntry.arguments?.getString("name") ?: "Chat"
                ChatDetailScreen(name, onBack = { navController.popBackStack() })
            }
        }
    }
}
