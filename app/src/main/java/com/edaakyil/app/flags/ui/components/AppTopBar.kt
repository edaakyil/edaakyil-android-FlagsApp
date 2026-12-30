package com.edaakyil.app.flags.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.edaakyil.app.flags.R
import com.edaakyil.app.flags.ui.navigation.TopBarMode
import com.edaakyil.app.flags.ui.util.AppIcons
import com.edaakyil.app.flags.ui.util.rememberAppIconPainter

@Composable
fun AppTopBar(
    mode: TopBarMode,
    onOpenDrawer: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(top = 16.dp, bottom = 12.dp, start = 8.dp, end = 16.dp)
                .height(56.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onOpenDrawer,
                modifier = Modifier.size(48.dp)
            ) {
                Icon(
                    painter = rememberAppIconPainter(AppIcons.Menu),
                    contentDescription = stringResource(R.string.hamburger_menu)
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            when (mode) {
                is TopBarMode.Title -> {
                    Text(
                        text = stringResource(mode.titleResId),
                        maxLines = 1,
                        style = MaterialTheme.typography.titleLarge,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                }

                is TopBarMode.Search -> {
                    Box(
                        modifier = Modifier.weight(1f).padding(top = 6.dp)
                    ) {
                        SearchBarInput(
                            query = mode.query,
                            onQueryRemove = mode.onQueryRemove,
                            onQueryChange = mode.onQueryChange,
                            onSearchSubmit = mode.onSearchSubmit,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}

/*
@Composable
fun AppTopBar(
    mode: TopBarMode,
    onOpenDrawer: () -> Unit,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        title = {
            Box(
                contentAlignment = Alignment.CenterStart,
                modifier = Modifier.fillMaxWidth().height(FixedTopBarHeight)
            ) {
                when (mode) {
                    is TopBarMode.Title ->
                        Text(
                            text = stringResource(mode.titleResId),
                            overflow = TextOverflow.Ellipsis,
                            maxLines = 1
                        )

                    is TopBarMode.Search ->
                        SearchBarInput(
                            query = mode.query,
                            onQueryRemove = mode.onQueryRemove,
                            onQueryChange = mode.onQueryChange,
                            onSearchSubmit = mode.onSearchSubmit,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                        )
                }
            }
        },
        navigationIcon = {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.height(FixedTopBarHeight)
            ) {
                IconButton(
                    onClick = onOpenDrawer,
                    modifier = Modifier.size(48.dp)
                ) {
                    Icon(
                        painter = rememberAppIconPainter(AppIcons.Menu),
                        contentDescription = stringResource(R.string.hamburger_menu)
                    )
                }
            }
        },
        modifier = modifier.height(FixedTopBarHeight),
        windowInsets = TopAppBarDefaults.windowInsets.add(
            WindowInsets(top = 16.dp)
        )
    )
}*/
