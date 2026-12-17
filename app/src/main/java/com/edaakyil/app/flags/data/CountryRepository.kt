package com.edaakyil.app.flags.data

import android.content.Context
import com.edaakyil.app.flags.model.Country
import com.edaakyil.app.flags.model.DataFile
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CountryRepository @Inject constructor(
    private val json: Json,
    @ApplicationContext private val context: Context
) {
    val allCountries: List<Country> by lazy {
        context.assets.open(ASSET_COUNTRIES_DATA)
            .bufferedReader()
            .use { json.decodeFromString<DataFile<Country>>(it.readText()).data }
    }

    private val byAlpha3: Map<String, Country> by lazy {
        allCountries.associateBy { it.codes.alpha3 }
    }

    private val byContinentCode: Map<String, List<Country>> by lazy {
        allCountries.groupBy { it.continentCode }
    }

    fun getCountryByCode(alpha3: String): Country? = byAlpha3[alpha3]

    fun getCountriesByContinentCode(code: String): List<Country> =
        byContinentCode[code].orEmpty()
}

val Country.flagUri: String
    get() = "$ASSET_IMAGES_ROOT/countries/${codes.alpha3.lowercase()}.svg"
