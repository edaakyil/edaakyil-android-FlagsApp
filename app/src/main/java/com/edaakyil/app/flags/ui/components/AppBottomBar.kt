package com.edaakyil.app.flags.ui.components

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import com.edaakyil.app.flags.ui.navigation.AppDestination

@Composable
fun AppBottomBar(
    items: List<AppDestination>,
    currentDestination: NavDestination?,
    onNavigate: (Any) -> Unit,
    modifier: Modifier = Modifier
) {
    // It may be build-in BottomNavigation composable function
    NavigationBar(modifier = modifier) {
        items.forEach { item ->
            val route = item.route ?: return@forEach
            val selected = currentDestination?.hasRoute(item.routeClass) == true
            val title = stringResource(item.titleResId)

            // It may be BottomNavigationItem build-in composable function
            NavigationBarItem(
                selected = selected,
                onClick = { onNavigate(route) },
                label = { Text(title) },
                icon = {
                    item.iconResId?.let { resId ->
                        Icon(painter = painterResource(resId), contentDescription = title)
                    }
                }
            )
        }
    }
}