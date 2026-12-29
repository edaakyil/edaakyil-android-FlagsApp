package com.edaakyil.app.flags.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.edaakyil.app.flags.R
import com.edaakyil.app.flags.ui.theme.FlagsTheme

@Composable
fun BookmarkButton(
    isMarked: Boolean,
    onIconClicked: () -> Unit,
    modifier: Modifier = Modifier,
    iconSize: Dp = 32.dp
) {
    IconButton(
        modifier = modifier,
        onClick = onIconClicked
    ) {
        Icon(
            painter = painterResource(if (!isMarked) R.drawable.bookmark else R.drawable.bookmark_fill),
            contentDescription = stringResource(R.string.bookmark_icon),
            modifier = Modifier.size(iconSize)
        )
    }
}

@Composable
fun StarButton(
    isStarted: Boolean,
    onStarIconClicked: () -> Unit,
    modifier: Modifier = Modifier,
    iconSize: Dp = 32.dp
) {
    IconButton(
        modifier = modifier,
        onClick = onStarIconClicked
    ) {
        Icon(
            painter = painterResource(if (!isStarted) R.drawable.star else R.drawable.star_filled),
            contentDescription = stringResource(R.string.star_icon),
            modifier = Modifier.size(iconSize)
        )
    }
}

@Composable
private fun NavigationButtonsRow(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Button(
            onClick = {},
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = "Back",
                fontSize = 16.sp
            )
        }

        Button(
            onClick = {},
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = "Next",
                fontSize = 16.sp
            )
        }
    }
}

@Preview
@Composable
private fun BookmarkButtonPreview() {
    FlagsTheme {
        BookmarkButton(
            isMarked = false,
            onIconClicked = {}
        )
    }
}

@Preview
@Composable
private fun StarButtonPreview() {
    FlagsTheme {
        StarButton(
            isStarted = false,
            onStarIconClicked = {}
        )
    }
}