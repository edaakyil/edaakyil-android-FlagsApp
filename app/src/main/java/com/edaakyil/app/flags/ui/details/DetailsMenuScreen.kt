package com.edaakyil.app.flags.ui.details

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Devices.PIXEL_XL
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.edaakyil.app.flags.data.ContinentRepository
import com.edaakyil.app.flags.model.Continent
import com.edaakyil.app.flags.ui.components.ContinentCard
import com.edaakyil.app.flags.ui.theme.FlagsTheme

@Composable
fun DetailsMenuScreen(
    onContinentClicked: (String) -> Unit,
    modifier: Modifier = Modifier,
    continents: List<Continent> = ContinentRepository().continents
) {
    StaticContinentGrid(
        continents = continents,
        onContinentClicked = onContinentClicked,
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 16.dp)
    )

    /*FlexBox(
        config = {
            gap(16.dp)
            wrap(FlexWrap.Wrap)
            maxItemsInEachLine(3)
            direction(FlexDirection.Row)
            alignItems(FlexAlignItems.Stretch)
            alignContent(FlexAlignContent.Stretch)
            justifyContent(FlexJustifyContent.Center)
        },
        modifier = modifier
            .fillMaxHeight()
            .padding(horizontal = 16.dp, vertical = 32.dp)
    ) {
        continents.forEach { continent ->
            ContinentCardElement(
                continent = continent,
                onCardClicked = { onContinentClicked(continent.code) },
//                modifier = Modifier.flex {
//                    basis(192.dp)
//                    grow(1f)
//                    shrink(0f)
//                    alignSelf(FlexAlignSelf.Center)
//                }
                    //.heightIn(min = 150.dp)
                    //.widthIn(min = 192.dp)
            )
        }
    }*/

    /*Grid(
        config = {
            flow = GridFlow.Column
            gap(all = 16.dp)
            repeat(times = 2) {
                column(size = GridTrackSize.Auto)
                //column(1.fr)
                //column(0.5f)
                //column(size = 180.dp)
            }
            repeat(4) {
                row(0.08f)
                //row(192.dp)
                //row(GridTrackSize.Auto)
                //row(1.fr)
            }
        },
        modifier = modifier.fillMaxSize().padding(all = 16.dp)
    ) {
        continents.forEach { continent ->
            ContinentCardElement(
                continent = continent,
                onCardClicked = { onContinentClicked(continent.code) },
                //modifier = Modifier.heightIn(min = 150.dp)
            )
        }
    }*/
}

@Composable
fun StaticContinentGrid(
    continents: List<Continent>,
    onContinentClicked: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    BoxWithConstraints(modifier = modifier) {
        val gap = 12.dp
        val columns = when {
            maxWidth >= 840.dp -> 4
            maxWidth >= 600.dp -> 3
            else -> 2
        }
        val rows = continents.chunked(columns)

        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(gap)
        ) {
            rows.forEach { rowItems ->
                Row(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(gap)
                ) {
                    rowItems.forEach { continent ->
                        ContinentCard(
                            continent = continent,
                            onCardClicked = { onContinentClicked(continent.code) },
                            modifier = Modifier.weight(1f).fillMaxSize()
                        )
                    }

                    repeat(columns - rowItems.size) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Preview(device = PIXEL_XL)
@Composable
private fun DetailsMenuScreenPreview() {
    FlagsTheme {
        DetailsMenuScreen({})
    }
}