package com.edaakyil.app.flags.data.database.dto

import androidx.annotation.DrawableRes
import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "continents")
data class ContinentEntityDto(
    @PrimaryKey
    @ColumnInfo(name = "continent_code")
    val continentCode: String,
    val name: String,
    @ColumnInfo(name = "image_res_id")
    @DrawableRes val imageResId: Int,
)