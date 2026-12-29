package com.edaakyil.app.flags.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import com.edaakyil.app.flags.R
import com.edaakyil.app.flags.ui.navigation.AppDestination

@Composable
fun AppDrawerContent(
    items: List<AppDestination>,
    currentDestination: NavDestination?,
    onNavigate: (Any) -> Unit,
    modifier: Modifier = Modifier
) {
    ModalDrawerSheet(
        modifier = modifier.widthIn(min = 200.dp, max = 210.dp),
    ) {
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()//.padding(horizontal = 12.dp, vertical = 4.dp)
        ) {
            //Spacer(Modifier.width(16.dp))

            Icon(
                painter = painterResource(R.drawable.flag_circle),
                contentDescription = null,
                modifier = Modifier.size(48.dp).padding(vertical = 4.dp)
            )

            /*Text(
                text = stringResource(R.string.app_name),
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 16.dp)
            )*/
        }

        HorizontalDivider(
            modifier = Modifier.padding(vertical = 4.dp)
        )

        items.forEachIndexed { index, item ->
            val route = item.route ?: return@forEachIndexed
            val selected = currentDestination?.hasRoute(item.routeClass) == true
            val title = stringResource(item.titleResId)

            if (index > items.size - 2) {
                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 4.dp)
                )
            }

            NavigationDrawerItem(
                label = { Text(title) },
                selected = selected,
                onClick = { onNavigate(route) },
                icon = {
                    item.iconResId?.let { resId ->
                        Icon(
                            painter = painterResource(resId),
                            contentDescription = title
                        )
                    }
                },
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
            )
        }
    }
}