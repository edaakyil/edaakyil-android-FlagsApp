package com.edaakyil.app.flags.ui

import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.edaakyil.app.flags.ui.components.AppDrawerContent
import com.edaakyil.app.flags.ui.navigation.AppDestinations
import com.edaakyil.app.flags.ui.navigation.FlagsNavHost
import com.edaakyil.app.flags.ui.navigation.navigateToTopLevel
import com.edaakyil.app.flags.ui.theme.FlagsTheme
import kotlinx.coroutines.launch


@Composable
fun FlagsApp() {
    FlagsTheme {
        val scope = rememberCoroutineScope()
        val navController = rememberNavController()
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentDestination = AppDestinations.fromDestination(navBackStackEntry?.destination)
        val drawerState: DrawerState = rememberDrawerState(DrawerValue.Closed)

        LaunchedEffect(currentDestination.showDrawer) {
            if (!currentDestination.showDrawer && drawerState.isOpen) {
                drawerState.snapTo(DrawerValue.Closed)
            }
        }

        //val navigateToTopLevel: (Any) -> Unit = { route ->
        //    scope.launch { drawerState.close() }
        //    navController.navigate(route) {
        //        popUpTo(navController.graph.startDestinationId) { saveState = true }
        //        launchSingleTop = true
        //        restoreState = true
        //    }
        //}

        val onNavigateTopLevel: (Any) -> Unit = { route ->
            scope.launch { drawerState.close() }
            navController.navigateToTopLevel(route)
        }

        ModalNavigationDrawer(
            drawerState = drawerState,
            gesturesEnabled = currentDestination.showDrawer,
            drawerContent = {
                AppDrawerContent(
                    items = AppDestinations.drawerItems,
                    currentDestination = navBackStackEntry?.destination,
                    onNavigate = onNavigateTopLevel
                    //onNavigate = { route ->
                    //    scope.launch { drawerState.close() }
                    //    navController.navigateSingleTopTo(route)
                    //}
                )
            }
        ) {
            FlagsNavHost(
                navController = navController,
                onOpenDrawer = { scope.launch { drawerState.open() } },
                currentDestination = navBackStackEntry?.destination,
                onNavigateTopLevel = onNavigateTopLevel,
            )
        }
    }
}

@Preview
@Composable
private fun FlagsAppPreview() {
    FlagsTheme {
        FlagsApp()
    }
}

