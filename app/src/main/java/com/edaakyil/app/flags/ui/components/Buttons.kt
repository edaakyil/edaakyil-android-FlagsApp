package com.edaakyil.app.flags.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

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