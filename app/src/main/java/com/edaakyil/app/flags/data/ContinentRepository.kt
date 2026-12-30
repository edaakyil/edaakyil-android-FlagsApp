package com.edaakyil.app.flags.data

import com.edaakyil.app.flags.R
import com.edaakyil.app.flags.model.Continent
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ContinentRepository @Inject constructor() {

    val continents: List<Continent> = listOf(
        Continent(code = "NA", name = "North America", iconResId = R.drawable.continent_na, countOfCountry = 42),
        Continent(code = "SA", name = "South America", iconResId = R.drawable.continent_sa, countOfCountry = 14),
        Continent(code = "EU", name = "Europe", iconResId = R.drawable.continent_eu, countOfCountry = 52),
        Continent(code = "AS", name = "Asia", iconResId = R.drawable.continent_as, countOfCountry = 52),
        Continent(code = "AF", name = "Africa", iconResId = R.drawable.continent_af, countOfCountry = 58),
        Continent(code = "OC", name = "Oceania", iconResId = R.drawable.continent_oc, countOfCountry = 28),
        Continent(code = "AN", name = "Antarctica", iconResId = R.drawable.continent_an, countOfCountry = 4)
    )

    private val byCode: Map<String, Continent> by lazy {
        continents.associateBy { it.code }
    }

    fun getNameByCode(code: String): String? = byCode[code]?.name
    //fun getNameByCode(code: String): String? = continents.firstOrNull { it.code == code }?.name

    fun getContinentByCode(code: String): Continent? = byCode[code]
    //fun getContinentByCode(code: String): Continent? = continents.firstOrNull { it.code == code }
}
