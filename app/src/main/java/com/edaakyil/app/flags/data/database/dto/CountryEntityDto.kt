package com.edaakyil.app.flags.data.database.dto

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "countries")
data class CountryEntityDto(
    @PrimaryKey
    @ColumnInfo(name = "country_code_alpha2")
    val alpha2: String,
    @ColumnInfo(name = "country_code_alpha3")
    val alpha3: String,
    @ColumnInfo(name = "common_name")
    val commonName: String,
    @ColumnInfo(name = "official_name")
    val officialName: String,
    val capital: String?,
    @ColumnInfo(name = "official_language")
    val officialLanguage: String?,
    @ColumnInfo(name = "is_sovereign_state")
    val isSovereignState : Boolean,
    val currency: String?,
    @ColumnInfo(name = "total_area")
    val totalArea: Double,
    @ColumnInfo(name = "calling_code")
    val callingCode: String?,
    val timezone: String?,
    @ColumnInfo(name = "flag_png_url")
    val flagPngUrl: String?,
    @ColumnInfo(name = "flag_svg_url")
    val flagSvgUrl: String?,
    @ColumnInfo(name = "flag_icon_res_id")
    val flagIconResId: Int?,
)