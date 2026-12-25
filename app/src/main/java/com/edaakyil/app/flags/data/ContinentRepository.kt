package com.edaakyil.app.flags.data

import com.edaakyil.app.flags.R
import com.edaakyil.app.flags.model.Continent
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ContinentRepository @Inject constructor() {
    val continents: List<Continent> = listOf(
        Continent(code = "NA", name = "North America", image = "africa_continent.png", iconResId = R.drawable.continent_na, countOfCountry = 42),
        Continent(code = "SA", name = "South America", image = "africa_continent.png", iconResId = R.drawable.continent_sa, countOfCountry = 14),
        Continent(code = "EU", name = "Europe", image = "africa_continent.png", iconResId = R.drawable.continent_eu, countOfCountry = 52),
        Continent(code = "AS", name = "Asia", image = "africa_continent.png", iconResId = R.drawable.continent_as, countOfCountry = 52),
        Continent(code = "AF", name = "Africa", image = "africa_continent.png", iconResId = R.drawable.continent_af, countOfCountry = 58),
        Continent(code = "OC", name = "Oceania", image = "africa_continent.png", iconResId = R.drawable.continent_oc, countOfCountry = 28),
        Continent(code = "AN", name = "Antarctica", image = "africa_continent.png", iconResId = R.drawable.continent_an, countOfCountry = 4)
    )

    fun getNameByCode(code: String): String? =
        continents.firstOrNull { it.code == code }?.name

    fun getContinentByCode(code: String): Continent? =
        continents.firstOrNull { it.code == code }
}

val Continent.imageUri: String
    get() = image.let { "$ASSET_IMAGES_ROOT/continents/$it" }

val Continent.imageContinentUri: String
    get() = "$ASSET_IMAGES_ROOT/continents/continent_${code.lowercase()}.svg"

val Continent.imageContinentOnGlobeUri: String
    get() = "$ASSET_IMAGES_ROOT/continents/globe_${code.lowercase()}.svg.png"
