package com.edaakyil.app.flags.data.database

import android.content.Context
import androidx.room3.Database
import androidx.room3.Room
import androidx.room3.RoomDatabase
import com.edaakyil.app.flags.data.database.dao.FlagsDao
import com.edaakyil.app.flags.data.database.dto.ContinentEntityDto
import com.edaakyil.app.flags.data.database.dto.ContinentToCountryEntityDto
import com.edaakyil.app.flags.data.database.dto.CountryEntityDto
import com.edaakyil.app.flags.data.database.dto.OrganizationEntityDto
import com.edaakyil.app.flags.data.database.dto.OrganizationToCountryEntityDto

/**
 * Database class with a singleton Instance object.
 */
@Database(
    entities = [
        CountryEntityDto::class,
        ContinentEntityDto::class,
        OrganizationEntityDto::class,
        ContinentToCountryEntityDto::class,
        OrganizationToCountryEntityDto::class
    ],
    version = 1,
    exportSchema = false
)
abstract class FlagsDatabase : RoomDatabase() {
    abstract fun flagsDao(): FlagsDao

    companion object {
        @Volatile
        private var Instance: FlagsDatabase? = null

        // context is the application context
        fun getDatabase(context: Context): FlagsDatabase {
            // if the Instance is not null, return it, otherwise create a new database instance.
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(context, FlagsDatabase::class.java, "flags_database")
                    .build()
                    .also { Instance = it }
            }
        }
    }
}