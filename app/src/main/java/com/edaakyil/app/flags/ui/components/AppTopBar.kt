package com.edaakyil.app.flags.ui.components

import androidx.annotation.StringRes
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import com.edaakyil.app.flags.R
import com.edaakyil.app.flags.ui.util.AppIcons
import com.edaakyil.app.flags.ui.util.rememberAppIconPainter

@Composable
fun AppTopBar(
    showDrawer: Boolean,
    @StringRes titleResId: Int,
    onOpenDrawer: () -> Unit,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        title = {
            Text(
                text = stringResource(titleResId),
                overflow = TextOverflow.Ellipsis,
                maxLines = 1
            )
        },
        navigationIcon = {
            if (showDrawer) {
                IconButton(onClick = onOpenDrawer) {
                    Icon(
                        painter = rememberAppIconPainter(AppIcons.Menu),
                        contentDescription = stringResource(R.string.hamburger_menu)
                    )
                }
            }
        },
        modifier = modifier
    )
}