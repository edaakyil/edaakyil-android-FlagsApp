package com.edaakyil.app.flags.data.di

import com.edaakyil.app.flags.BuildConfig.MARS_PHOTOS_BASE_URL
import com.edaakyil.app.flags.data.network.IMarsPhotosApiService
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    @Provides
    @Singleton
    fun provideJson(): Json = Json {
        ignoreUnknownKeys = true
    }

    @Provides
    @Singleton
    fun provideMarsPhotosApiService(json: Json): IMarsPhotosApiService {
        val retrofit =  Retrofit.Builder()
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .baseUrl(MARS_PHOTOS_BASE_URL)
            .build()

        return retrofit.create(IMarsPhotosApiService::class.java)
    }
}