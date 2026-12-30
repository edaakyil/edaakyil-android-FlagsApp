package com.edaakyil.app.flags.model

import com.edaakyil.app.flags.data.ASSET_IMAGES_ROOT
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Country(
    @SerialName("country_codes")
    val codes: CountryCodes,
    val names: Names,
    val capital: String? = null,
    @SerialName("official_language")
    val officialLanguage: String? = null,
    val independent: Boolean,
    val currency: String? = null,
    @SerialName("total_area")
    val totalArea: Double,
    @SerialName("calling_code")
    val callingCode: String? = null,
    val timezone: String? = null,
    @SerialName("continent_code")
    val continentCode: String,
    @SerialName("highest_point")
    val highestPoint: ElevationPoint? = null,
    @SerialName("lowest_point")
    val lowestPoint: ElevationPoint? = null
)

@Serializable
data class Names(
    val common: String,
    val official: String
)

@Serializable
data class CountryCodes(
    val alpha2: String,
    val alpha3: String
)

@Serializable
data class ElevationPoint(val name: String, val height: Double)

val Country.flagUri: String
    get() = "$ASSET_IMAGES_ROOT/countries/${codes.alpha3.lowercase()}.svg"

//@Serializable
//data class Flags(
//    val png: String? = null,
//    val svg: String? = null,
//    val icon: String? = null
//)

/*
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
*/