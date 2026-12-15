package com.edaakyil.app.flags.data.database.dto

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.ForeignKey
import androidx.room3.PrimaryKey

@Entity(
    tableName = "organization_to_countries",
    foreignKeys = [
        ForeignKey(
            entity = OrganizationEntityDto::class,
            parentColumns = arrayOf("organization_code"),
            childColumns = arrayOf("organization_code"),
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
data class OrganizationToCountryEntityDto(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "organization_to_country_id")
    val id: Int = 0,
    @ColumnInfo(name = "organization_code")
    val organizationCode: String,
    @ColumnInfo(name = "country_code_alpha2")
    val countryCode: String
)