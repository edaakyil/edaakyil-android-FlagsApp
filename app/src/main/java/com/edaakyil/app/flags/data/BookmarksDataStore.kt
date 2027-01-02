package com.edaakyil.app.flags.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import okio.IOException
import javax.inject.Inject
import javax.inject.Singleton

private val Context.bookmarksDataStore by preferencesDataStore(name = BOOKMARKS_PREFERENCES)

@Singleton
class BookmarksDataStore @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private object Keys {
        val BOOKMARKED_ALPHA3_CODES = stringSetPreferencesKey(name = "bookmarked_alpha3_codes")
    }

    val bookmarkedCountryCodes: Flow<Set<String>> = context.bookmarksDataStore.data
        .catch { exception ->
            if (exception is IOException) emit(emptyPreferences()) else throw exception
        }
        .map { prefs ->
            prefs[Keys.BOOKMARKED_ALPHA3_CODES]
                .orEmpty()
                .map { it.trim().uppercase() }
                .toSet()
        }

    suspend fun toggleBookmark(alpha3: String) {
        val countryCode = alpha3.trim().uppercase()

        context.bookmarksDataStore.edit { prefs ->
            val current = prefs[Keys.BOOKMARKED_ALPHA3_CODES]
                .orEmpty()
                .map { it.trim().uppercase() }
                .toMutableSet()

            if (!current.add(countryCode)) {
                current.remove(countryCode)
            }

            prefs[Keys.BOOKMARKED_ALPHA3_CODES] = current
        }
    }

    suspend fun addBookmark(alpha3: String) {
        val countryCode = alpha3.trim().uppercase()

        context.bookmarksDataStore.edit { prefs ->
            val current = prefs[Keys.BOOKMARKED_ALPHA3_CODES]
                .orEmpty()
                .map { it.trim().uppercase() }
                .toMutableSet()

            current.add(countryCode)
            prefs[Keys.BOOKMARKED_ALPHA3_CODES] = current

        }
    }

    suspend fun removeBookmark(alpha3: String) {
        val countryCode = alpha3.trim().uppercase()

        context.bookmarksDataStore.edit { prefs ->
            val current = prefs[Keys.BOOKMARKED_ALPHA3_CODES]
                .orEmpty()
                .map { it.trim().uppercase() }
                .toMutableSet()

            current.remove(countryCode)
            prefs[Keys.BOOKMARKED_ALPHA3_CODES] = current
        }
    }
}