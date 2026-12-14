package com.edaakyil.app.flags.data

import com.edaakyil.app.flags.R
import com.edaakyil.app.flags.model.Continent

object ContinentsData {
    val continentsList = listOf(
        Continent(continentCode = "NA", name = "North America", imageResId = R.drawable.africa_continent, countries = CountriesData.southAmericaCountries.toList()),
        Continent(continentCode = "SA", name = "South America", imageResId = R.drawable.africa_continent, countries = CountriesData.southAmericaCountries.toList()),
        Continent(continentCode = "EU", name = "Europe", imageResId = R.drawable.africa_continent, countries = CountriesData.europeCountries.toList()),
        Continent(continentCode = "AS", name = "Asia", imageResId = R.drawable.africa_continent, countries = CountriesData.southAmericaCountries.toList()),
        Continent(continentCode = "AF", name = "Africa", imageResId = R.drawable.africa_continent, countries = CountriesData.southAmericaCountries.toList()),
        Continent(continentCode = "OC", name = "Oceania", imageResId = R.drawable.africa_continent, countries = CountriesData.oceaniaCountries.toList()),
        Continent(continentCode = "AN", "Antarctica", imageResId = R.drawable.africa_continent, countries = CountriesData.southAmericaCountries.toList())
    )

    fun getContinent(continentName: String): Continent = continentsList.find { it.name == continentName } ?: continentsList[0]
}


/*
val continentsList = listOf(
    "North America" to 23,
    "South America" to 12,
    "Europe" to 50,
    "Asia" to 54,
    "Africa" to 54,
    "Australia" to 2,
    "Antarctica" to 7
)
 */

//private val quizSubTitlesList = listOf("North America", "South America", "Europe", "Asia", "Africa", "Australia", "Antarctica", "Mixed")
