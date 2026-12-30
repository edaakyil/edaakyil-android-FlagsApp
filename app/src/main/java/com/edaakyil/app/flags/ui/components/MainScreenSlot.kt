package com.edaakyil.app.flags.ui.components

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavDestination
import com.edaakyil.app.flags.ui.navigation.AppDestination

@Composable
fun MainScreenSlot(
    items: List<AppDestination>,
    destination: AppDestination,
    currentDestination: NavDestination?,
    onOpenDrawer: () -> Unit,
    onNavigate: (Any) -> Unit,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    onSearchSubmit: (String) -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    var isNavigationRailVisible by rememberSaveable { mutableStateOf(false) }

    BackHandler(enabled = isNavigationRailVisible) {
        isNavigationRailVisible = false
    }

    Scaffold(
        modifier = modifier,
        topBar = {
            /*if (destination.showTopBar) {
                AppTopBar(
                    destination = destination,
                    onOpenDrawer = onOpenDrawer,
                    searchQuery = searchQuery,
                    onSearchQueryChange = onSearchQueryChange,
                    onSearchSubmit = onSearchSubmit
                )
            }*/
        },
        bottomBar = {
            /*if (destination.showBottomBar) {
                AppBottomBar(
                    items = items,
                    onNavigate = onNavigate,
                    currentDestination = currentDestination
                )
            }*/
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            content()

            AnimatedVisibility(
                visible = isNavigationRailVisible,
                enter = slideInHorizontally(initialOffsetX = { -it }),
                exit = slideOutHorizontally(targetOffsetX = { -it }),
            ) {
                Row(modifier = Modifier.fillMaxSize()) {
                    AppNavRail(
                        items = items,
                        currentDestination = currentDestination,
                        onNavigate = {
                            isNavigationRailVisible = false
                            onNavigate(it)
                        }
                    )

                    Spacer(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .background(Color(0x66000000))
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null
                            ) {
                                isNavigationRailVisible = false
                            }
                    )
                }
            }
        }
    }
}