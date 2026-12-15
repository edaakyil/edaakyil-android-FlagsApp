package com.edaakyil.app.flags.data.database.dto

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.ForeignKey
import androidx.room3.PrimaryKey

@Entity(
    tableName = "continent_to_countries",
    foreignKeys = [
        ForeignKey(
            entity = ContinentEntityDto::class,
            parentColumns = arrayOf("continent_code"),
            childColumns = arrayOf("continent_code"),
            onUpdate = ForeignKey.CASCADE,
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = CountryEntityDto::class,
            parentColumns = arrayOf("country_code_alpha2"),
            childColumns = arrayOf("country_code_alpha2"),
            onUpdate = ForeignKey.CASCADE,
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class ContinentToCountryEntityDto(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "continent_to_country_id")
    val id: Int = 0,
    @ColumnInfo(name = "continent_code")
    val continentCode: String,
    @ColumnInfo(name = "country_code_alpha2")
    val countryCode: String
)