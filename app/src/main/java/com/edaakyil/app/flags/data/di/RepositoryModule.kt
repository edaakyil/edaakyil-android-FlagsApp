package com.edaakyil.app.flags.data.di

import com.edaakyil.app.flags.data.CountryRepository
import com.edaakyil.app.flags.data.ICountryRepository
import com.edaakyil.app.flags.data.ISearchRepository
import com.edaakyil.app.flags.data.SearchRepository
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
    abstract fun bindSearchRepository(impl: SearchRepository): ISearchRepository

    @Binds
    @Singleton
    abstract fun bindCountryRepository(impl: CountryRepository): ICountryRepository
}

