package com.edaakyil.app.flags.data

import com.edaakyil.app.flags.model.Country
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
//import javax.inject.Singleton

interface SearchRepository {
    suspend fun searchCountries(query: String): List<Country>
}

class SearchRepositoryImpl @Inject constructor(
    private val countryRepository: CountryRepository
) : SearchRepository {

    override suspend fun searchCountries(query: String): List<Country> =
        withContext(Dispatchers.IO) {
            val normalized = query.trim()
            if (normalized.isEmpty()) return@withContext emptyList()

            countryRepository
                .getAllCountries()
                .filter { country ->
                    country.names.official.contains(normalized, ignoreCase = true) ||
                            country.names.common.contains(normalized, ignoreCase = true) ||
                            country.codes.alpha3.contains(normalized, ignoreCase = true) ||
                            country.codes.alpha2.contains(normalized, ignoreCase = true)
                }
        }
}

/*
@Singleton
class SearchRepository @Inject constructor(
    private val countryRepository: CountryRepository
) {

    suspend fun searchCountries(query: String): List<Country> =
        withContext(Dispatchers.IO) {
            val normalized = query.trim()
            if (normalized.isEmpty()) return@withContext emptyList()

            countryRepository
                .allCountries // veya API/Room'da doğrudan WHERE name LIKE ...
                .filter { country ->
                    country.names.common.contains(normalized, ignoreCase = true) ||
                            country.codes.alpha3.contains(normalized, ignoreCase = true)
                }
        }
}
 */