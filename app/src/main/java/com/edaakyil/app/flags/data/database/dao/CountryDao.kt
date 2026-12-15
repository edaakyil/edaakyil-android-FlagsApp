package com.edaakyil.app.flags.data.database.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Update
import com.edaakyil.app.flags.data.database.dto.CountryEntityDto
import kotlinx.coroutines.flow.Flow

@Dao
interface CountryDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertCountry(country: CountryEntityDto)

    @Update
    suspend fun updateCountry(country: CountryEntityDto)

    @Delete
    suspend fun deleteCountry(country: CountryEntityDto)

    @Query("select * from countries where country_code_alpha2 = :alpha2")
    fun getCountry(alpha2: String): Flow<CountryEntityDto>

    @Query("select * from countries group by continent_code")
    fun getAllCountries(): Flow<List<CountryEntityDto>>

    @Query("select * from countries where continent_code = :continentCode")
    fun getAllCountriesByContinentCode(continentCode: String): Flow<List<CountryEntityDto>>
}