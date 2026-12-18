package com.veil.app.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Shield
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
import com.veil.app.ui.screens.ChatDetailScreen
import com.veil.app.ui.screens.ChatsScreen
import com.veil.app.ui.screens.LinkingScreen
import com.veil.app.ui.screens.PrivacyScreen
import com.veil.app.ui.screens.SettingsScreen

sealed class Screen(val route: String, val title: String) {
    data object Chats : Screen("chats", "Chats")
    data object Privacy : Screen("privacy", "Privacy")
    data object Link : Screen("link", "Link")
    data object Settings : Screen("settings", "Settings")
    data object ChatDetail : Screen("chat/{name}", "Chat")
}

@Composable
fun VeilApp() {
    val navController = rememberNavController()
    val items = listOf(Screen.Chats, Screen.Privacy, Screen.Link, Screen.Settings)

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
                                    Screen.Chats -> Icons.Default.Chat
                                    Screen.Privacy -> Icons.Default.Shield
                                    Screen.Link -> Icons.Default.Link
                                    Screen.Settings -> Icons.Default.Settings
                                    else -> Icons.Default.Chat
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
            composable(Screen.Privacy.route) { PrivacyScreen() }
            composable(Screen.Link.route) { LinkingScreen() }
            composable(Screen.Settings.route) { SettingsScreen() }
            composable("chat/{name}") { backStackEntry ->
                val name = backStackEntry.arguments?.getString("name") ?: "Chat"
                ChatDetailScreen(name)
            }
        }
    }
}
