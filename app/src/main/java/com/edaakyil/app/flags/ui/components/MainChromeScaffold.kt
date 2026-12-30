package com.edaakyil.app.flags.ui.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination
import com.edaakyil.app.flags.ui.navigation.AppDestinations
import com.edaakyil.app.flags.ui.navigation.TopBarMode

@Composable
fun MainChromeScaffold(
    topBarMode: TopBarMode,
    showBottomBar: Boolean,
    currentDestination: NavDestination?,
    onOpenDrawer: () -> Unit,
    onNavigate: (Any) -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable (PaddingValues) -> Unit,
) {
    Scaffold(
        topBar = {
            AppTopBar(
                mode = topBarMode,
                onOpenDrawer = onOpenDrawer
            )
        },
        bottomBar = {
            if (showBottomBar) {
                AppBottomBar(
                    items = AppDestinations.bottomBarItems,
                    onNavigate = onNavigate,
                    currentDestination = currentDestination
                )
            }
        },
        modifier = modifier,
        content = content
    )
}