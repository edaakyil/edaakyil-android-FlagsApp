package com.edaakyil.app.flags.model

import androidx.annotation.DrawableRes
import com.edaakyil.app.flags.data.ASSET_IMAGES_ROOT

data class Continent(
    val code: String,
    val name: String,
    @DrawableRes val iconResId: Int,
    val countOfCountry: Int
)

//val Continent.imageUri: String
//    get() = image.let { "$ASSET_IMAGES_ROOT/continents/$it" }

val Continent.imageUri: String
    get() = "$ASSET_IMAGES_ROOT/continents/${code.lowercase()}.svg"

val Continent.imageContinentUri: String
    get() = "$ASSET_IMAGES_ROOT/continents/continent_${code.lowercase()}.svg"

val Continent.imageContinentOnGlobeUri: String
    get() = "$ASSET_IMAGES_ROOT/continents/globe_${code.lowercase()}.svg.png"