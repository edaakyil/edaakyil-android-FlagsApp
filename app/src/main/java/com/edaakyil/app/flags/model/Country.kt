package com.edaakyil.app.flags.model

import androidx.compose.runtime.Immutable

@Immutable
data class Country(
    val alpha2: String,
    val alpha3: String,
    val nameCommon: String,
    val nameOfficial: String,
    val capital: String?,
    val officialLanguage: String?,
    val isSovereignState : Boolean,
    val currency: String?,
    val totalArea: Double,
    val callingCode: String?,
    val timezone: String?,
    val flagPngUrl: String?,
    val flagSvgUrl: String?,
    val flagIconResId: Int?,
    val continentCode: String,
    val memberOfOrganizationCodes: List<String> // member of
    //val countryCodes: CountryCode,
    //val names: Names,
    //val flags: Flag?,
    //val highestPoint: HighestPoint?,
    //val lowestPoint: LowestPoint?,
)

/*
data class Names(
    val common: String,
    val official: String
)

data class Flags(
    val urlPng: String? = null,
    val urlSvg: String? = null,
    val iconResId: Int? = null,
)

data class HighestPoint(
    val name: String,
    val height: Double,
)

data class LowestPoint(
    val name: String,
    val height: Double,
)

data class CountryCodes(
    val alpha2: String,
    val alpha3: String
)
*/