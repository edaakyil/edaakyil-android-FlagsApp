package com.edaakyil.app.flags.data.di

import com.edaakyil.app.flags.data.BookmarkRepositoryImpl
import com.edaakyil.app.flags.data.CountryRepositoryImpl
import com.edaakyil.app.flags.data.BookmarkRepository
import com.edaakyil.app.flags.data.CountryRepository
import com.edaakyil.app.flags.data.SearchRepository
import com.edaakyil.app.flags.data.SearchRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindSearchRepository(impl: SearchRepositoryImpl): SearchRepository

    @Binds
    @Singleton
    abstract fun bindCountryRepository(impl: CountryRepositoryImpl): CountryRepository

    @Binds
    @Singleton
    abstract fun bindBookmarksRepository(impl: BookmarkRepositoryImpl): BookmarkRepository
}

