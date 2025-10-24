package com.atta.myapp.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.atta.myapp.ui.Destinations

@Composable
fun BottomBar(navController: NavHostController) {
    val items = listOf(
        Destinations.DASHBOARD to Icons.Default.Home,
        Destinations.ADD to Icons.Default.Add,
        Destinations.DRAFTS to Icons.Default.List,
        Destinations.SETTINGS to Icons.Default.Settings
    )
    NavigationBar {
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentDestination = navBackStackEntry?.destination
        items.forEach { (route, icon) ->
            NavigationBarItem(
                selected = currentDestination?.hierarchy?.any { it.route == route } == true,
                onClick = { navController.navigate(route) },
                icon = { Icon(icon, contentDescription = route) },
                label = { Text(route) }
            )
        }
    }
}
