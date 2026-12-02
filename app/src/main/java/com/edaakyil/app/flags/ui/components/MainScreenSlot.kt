package com.edaakyil.app.flags.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.zIndex
import com.edaakyil.app.flags.ui.home.HomeScreen
import com.edaakyil.app.flags.ui.navigation.HomeDestination
import com.edaakyil.app.flags.ui.navigation.NavigationBarDestination
import com.edaakyil.app.flags.ui.navigation.navigationBarDestinations
import com.edaakyil.app.flags.ui.navigation.navigationBottomBarDestinations
import com.edaakyil.app.flags.ui.theme.FlagsTheme

@Composable
fun MainScreenSlot(
    currentDestination: NavigationBarDestination,
    onNavigationItemSelected: (NavigationBarDestination) -> Unit, // Parameter may be String
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    var isNavigationRailVisible by rememberSaveable { mutableStateOf(false) }

    Scaffold(
        modifier = modifier,
        topBar = { FlagsTopBar({ isNavigationRailVisible = !isNavigationRailVisible }) },
        bottomBar =  {
            FlagsBottomNavigation(
                allBarDestinations = navigationBottomBarDestinations,
                currentDestination = currentDestination,
                onTabSelected = onNavigationItemSelected
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            if (isNavigationRailVisible) {
                AnimatedVisibility(
                    visible = isNavigationRailVisible,
                    enter = slideInHorizontally(initialOffsetX = { -it }),
                    exit = slideOutHorizontally(targetOffsetX = { -it }),
                    modifier = Modifier.zIndex(2f)
                ) {
                    AppNavRail(
                        allDestinations = navigationBarDestinations,
                        currentDestination = currentDestination,
                        onTabSelected = {
                            isNavigationRailVisible = !isNavigationRailVisible
                            onNavigationItemSelected(it)
                        },
                        modifier = Modifier.zIndex(1f)
                    )

                    Spacer(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color(0x66000000))
                    )
                }
            }

            content()

            //Surface(
            //    color = Color.Red,
            //    modifier = Modifier.fillMaxSize()
            //) {
            //    content()
            //}
        }
    }
}

@Preview
@Composable
private fun MainScreenSlotPreview() {
    FlagsTheme {
        MainScreenSlot(
            currentDestination = HomeDestination,
            onNavigationItemSelected = {},
            modifier = Modifier.fillMaxSize(),
            content = { HomeScreen(Modifier.fillMaxSize()) }
        )
    }
}