package com.edaakyil.app.flags.data.database.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Update
import com.edaakyil.app.flags.data.database.dto.OrganizationEntityDto
import kotlinx.coroutines.flow.Flow

@Dao
interface OrganizationDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertOrganization(organization: OrganizationEntityDto)

    @Update
    suspend fun updateOrganization(organization: OrganizationEntityDto)

    @Delete
    suspend fun deleteOrganization(organization: OrganizationEntityDto)

    @Query("select * from organizations where organization_code = :organizationCode")
    fun getOrganization(organizationCode: String): Flow<OrganizationEntityDto>

    @Query("select * from organizations order by organization_code asc")
    fun getAllOrganizations(): Flow<List<OrganizationEntityDto>>
}