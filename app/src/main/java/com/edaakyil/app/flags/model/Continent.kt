package com.edaakyil.app.flags.model

import androidx.annotation.DrawableRes

data class Continent(
    val code: String,
    val name: String,
    val image: String,
    @DrawableRes val iconResId: Int,
    val countOfCountry: Int
)