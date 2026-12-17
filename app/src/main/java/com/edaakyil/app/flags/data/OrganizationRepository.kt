package com.edaakyil.app.flags.data

import android.content.Context
import com.edaakyil.app.flags.model.Country
import com.edaakyil.app.flags.model.DataFile
import com.edaakyil.app.flags.model.Organization
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class OrganizationRepository @Inject constructor(
    private val json: Json,
    @ApplicationContext private val context: Context,
    private val countryRepository: CountryRepository
) {
    val organizations: List<Organization> by lazy {
        context.assets.open(ASSET_ORGANIZATIONS_DATA)
            .bufferedReader()
            .use { json.decodeFromString<DataFile<Organization>>(it.readText()).data }
    }

    fun getOrganization(code: String): Organization? =
        organizations.firstOrNull { it.code == code }

    fun getMemberCountries(code: String): List<Country> =
        getOrganization(code)?.countriesCodes
            ?.mapNotNull { countryRepository.getCountryByCode(it) }
            .orEmpty()
}

val Organization.flagUri: String
    get() = "$ASSET_IMAGES_ROOT/organizations/${code.lowercase()}.webp"