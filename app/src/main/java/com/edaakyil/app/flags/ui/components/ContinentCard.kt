package com.edaakyil.app.flags.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.edaakyil.app.flags.data.ContinentRepository
import com.edaakyil.app.flags.model.Continent
import com.edaakyil.app.flags.ui.theme.FlagsTheme

@Composable
fun ContinentCard(
    continent: Continent,
    modifier: Modifier = Modifier,
    onCardClicked: () -> Unit = {}
) {
    ElevatedCard(
        onClick = onCardClicked,
        modifier = modifier
    ) {
        Column(
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.Top,
            modifier = Modifier.padding(start = 12.dp, end = 12.dp, top = 12.dp, bottom = 8.dp)
        ) {
            Text(
                maxLines = 1,
                text = continent.name,
                style = MaterialTheme.typography.headlineSmall,
                fontSize = 22.sp,
                //modifier = Modifier.padding(bottom = 4.dp)
            )

            Text(
                maxLines = 1,
                text = "${continent.countOfCountry} countries",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF514A55),
                //fontWeight = FontWeight.Light,
            )

            HorizontalDivider(
                modifier = Modifier.padding(bottom = 8.dp)
            )

            ShadowedImage(
                painter = painterResource(continent.iconResId),
                contentDescription = continent.name,
                modifier = Modifier.heightIn(min = 80.dp).weight(1f)
            )
        }
    }
}

@Preview
@Composable
private fun ContinentCardPreview() {
    FlagsTheme {
        ContinentCard(
            continent = ContinentRepository().continents[0],
            onCardClicked = {},
        )
    }
}