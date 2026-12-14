package com.edaakyil.app.flags.model

import androidx.annotation.DrawableRes
import androidx.compose.runtime.Immutable

@Immutable
data class Continent(
    val continentCode: String,
    val name: String,
    @DrawableRes val imageResId: Int,
    val countries: List<Country>
)