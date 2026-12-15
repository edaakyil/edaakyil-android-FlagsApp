package com.edaakyil.app.flags.data.database.dao

import androidx.room3.Dao

@Dao
interface FlagsDao {
    fun countryDao(): CountryDao
    fun continentDao(): ContinentDao
    fun organizationDao(): OrganizationDao
}