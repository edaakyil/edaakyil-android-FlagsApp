package com.edaakyil.app.flags.data

import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

interface BookmarkRepository {
    fun observeBookmarkedCountryCodes(): Flow<Set<String>>
    suspend fun toggleBookmark(alpha3: String)
    suspend fun removeBookmark(alpha3: String)
    suspend fun addBookmark(alpha3: String)
}

@Singleton
class BookmarkRepositoryImpl @Inject constructor(
    private val bookmarksDataStore: BookmarksDataStore
) : BookmarkRepository {

    override fun observeBookmarkedCountryCodes(): Flow<Set<String>> =
        bookmarksDataStore.bookmarkedCountryCodes

    override suspend fun toggleBookmark(alpha3: String) =
        bookmarksDataStore.toggleBookmark(alpha3)

    override suspend fun removeBookmark(alpha3: String) =
        bookmarksDataStore.removeBookmark(alpha3)

    override suspend fun addBookmark(alpha3: String) =
        bookmarksDataStore.addBookmark(alpha3)
}