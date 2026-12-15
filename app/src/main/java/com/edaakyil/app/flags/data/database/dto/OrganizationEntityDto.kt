package com.edaakyil.app.flags.data.database.dto

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "organizations")
data class OrganizationEntityDto(
    @PrimaryKey
    @ColumnInfo(name = "organization_code")
    val organizationCode: String,
    val name: String,
    @ColumnInfo(name = "flag_url")
    val flagUrl: String,
    @ColumnInfo(name = "icon_url")
    val iconUrl: String,
)