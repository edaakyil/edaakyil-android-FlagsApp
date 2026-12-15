package com.edaakyil.app.flags.data.database.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Update
import com.edaakyil.app.flags.data.database.dto.ContinentEntityDto
import kotlinx.coroutines.flow.Flow

@Dao
interface ContinentDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertContinent(continent: ContinentEntityDto)

    @Update
    suspend fun updateContinent(continent: ContinentEntityDto)

    @Delete
    suspend fun deleteContinent(continent: ContinentEntityDto)

    @Query("select * from continents where continent_code = :continentCode")
    fun getContinent(continentCode: String): Flow<ContinentEntityDto>

    @Query("select * from continents order by continent_code asc")
    fun getAllContinents(): Flow<List<ContinentEntityDto>>
}