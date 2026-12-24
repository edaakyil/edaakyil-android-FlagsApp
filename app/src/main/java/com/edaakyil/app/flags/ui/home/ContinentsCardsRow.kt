package com.edaakyil.app.flags.ui.home

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.edaakyil.app.flags.data.ContinentRepository
import com.edaakyil.app.flags.model.Continent
import com.edaakyil.app.flags.ui.components.ContinentCard
import com.edaakyil.app.flags.ui.theme.FlagsTheme

@Composable
fun ContinentsCardsRow(
    modifier: Modifier = Modifier,
    continents: List<Continent> = ContinentRepository().continents
) {
    Row(
        modifier = modifier.horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Spacer(modifier = Modifier.width(0.dp))

        continents.forEach {
            ContinentCard(
                continent = it,
            )
        }

        Spacer(modifier = Modifier.width(0.dp))
    }
}

@Preview
@Composable
private fun ContinentsCardsRowPreview() {
    FlagsTheme {
        ContinentsCardsRow()
    }
}