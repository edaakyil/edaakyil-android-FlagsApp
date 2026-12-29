package com.edaakyil.app.flags.ui.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.navigation.NavDestination
import com.edaakyil.app.flags.ui.navigation.AppDestination
import com.edaakyil.app.flags.ui.navigation.AppDestinations

@Composable
fun MainChromeScaffold(
    destination: AppDestination,
    currentDestination: NavDestination?,
    onOpenDrawer: () -> Unit,
    onNavigate: (Any) -> Unit,
    content: @Composable (PaddingValues) -> Unit
) {
    Scaffold(
        topBar = {
            if (destination.showTopBar) {
                AppTopBar(
                    //destination = destination,
                    showDrawer = destination.showDrawer,
                    titleResId = destination.titleResId,
                    onOpenDrawer = onOpenDrawer
                )
            }
        },
        bottomBar = {
            if (destination.showBottomBar) {
                AppBottomBar(
                    items = AppDestinations.bottomBarItems,
                    onNavigate = onNavigate,
                    currentDestination = currentDestination
                )
            }
        },
        content = content
    )
}