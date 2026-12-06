package com.edaakyil.app.flags.data.di

import com.edaakyil.app.flags.data.IMarsPhotosRepository
import com.edaakyil.app.flags.data.NetworkMarsPhotosRepository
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
    abstract fun bindMarsPhotosRepository(impl: NetworkMarsPhotosRepository): IMarsPhotosRepository
}