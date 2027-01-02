package com.edaakyil.app.flags.data

import android.content.Context
import com.edaakyil.app.flags.model.Country
import com.edaakyil.app.flags.model.DataFile
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.collections.associateBy

interface CountryRepository {
    suspend fun getAllCountries(): List<Country>
    suspend fun getCountryByCode(alpha3: String): Country?
    suspend fun getCountriesByContinentCode(continentCode: String): List<Country>
}

@Singleton
class CountryRepositoryImpl @Inject constructor(
    private val json: Json,
    @ApplicationContext private val context: Context
) : CountryRepository {

    private val mutex = Mutex()
    private var cache: CountryCache? = null

    private data class CountryCache(
        val allCountries: List<Country>,
        val byAlpha3: Map<String, Country>,
        val byContinentCode: Map<String, List<Country>>
    )

    private suspend fun getOrLoadCache(): CountryCache {
        cache?.let { return it }

        return mutex.withLock {
            cache?.let { return@withLock it }

            val loaded = withContext(Dispatchers.IO) {
                val countries = context.assets.open(ASSET_COUNTRIES_DATA)
                    .bufferedReader()
                    .use { json.decodeFromString<DataFile<Country>>(it.readText()).data }

                CountryCache(
                    allCountries = countries,
                    byAlpha3 = countries.associateBy { it.codes.alpha3 },
                    byContinentCode = countries.groupBy { it.continentCode }
                )
            }

            cache = loaded
            loaded
        }
    }

    override suspend fun getAllCountries(): List<Country> =
        getOrLoadCache().allCountries

    override suspend fun getCountryByCode(alpha3: String): Country? =
        getOrLoadCache().byAlpha3[alpha3]

    override suspend fun getCountriesByContinentCode(continentCode: String): List<Country> =
        getOrLoadCache().byContinentCode[continentCode].orEmpty()
}

/*@Singleton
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
}*/