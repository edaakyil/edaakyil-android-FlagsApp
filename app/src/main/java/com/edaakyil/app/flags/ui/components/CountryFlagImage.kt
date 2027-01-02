package com.edaakyil.app.flags.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import coil3.compose.AsyncImage
import com.edaakyil.app.flags.model.Country
import com.edaakyil.app.flags.model.flagUri

@Composable
fun CountryFlagImage(
    country: Country,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Fit,
) {
    val flagUri = rememberSaveable(country.codes.alpha3) {
        country.flagUri
    }

    AsyncImage(
        model = flagUri,
        contentDescription = country.names.common,
        contentScale = contentScale,
        modifier = modifier
    )
}