package com.edaakyil.app.flags.ui.components

import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import com.edaakyil.app.flags.R
import com.edaakyil.app.flags.ui.navigation.AppDestination
import com.edaakyil.app.flags.ui.navigation.AppDestinations.DeveloperCard
import com.edaakyil.app.flags.ui.navigation.DeveloperCardRoute

@Composable
fun AppNavRail(
    items: List<AppDestination>,
    currentDestination: NavDestination?,
    onNavigate: (Any) -> Unit,
    modifier: Modifier = Modifier
) {
    NavigationRail(
        header = {
            Icon(
                painter = painterResource(R.drawable.flag_circle),
                contentDescription = null
            )
        },
        modifier = modifier.widthIn(max = 80.dp)
    ) {
        HorizontalDivider()

        items.forEach { item ->
            val route = item.route ?: return@forEach
            val selected = currentDestination?.hasRoute(item.routeClass) == true
            val title = stringResource(item.titleResId)

            NavigationRailItem(
                selected = selected,
                alwaysShowLabel = false,
                onClick = { onNavigate(route) },
                label = { Text(title) },
                icon = {
                    item.iconResId?.let { resId ->
                        Icon(painter = painterResource(resId), contentDescription = title)
                    }
                }
            )
        }

        HorizontalDivider()

        NavigationRailItem(
            selected = currentDestination?.hasRoute(DeveloperCardRoute::class) == true,
            alwaysShowLabel = false,
            onClick = { onNavigate(DeveloperCard.route!!) },
            label = { Text(stringResource(DeveloperCard.titleResId)) },
            icon = {
                DeveloperCard.iconResId?.let { resId ->
                    Icon(
                        painter = painterResource(resId),
                        contentDescription = stringResource(DeveloperCard.titleResId)
                    )
                }
            }
        )
    }
}