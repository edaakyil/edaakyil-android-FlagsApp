package com.edaakyil.app.flags

import com.edaakyil.app.flags.data.IMarsPhotosRepository
import com.edaakyil.app.flags.data.NetworkMarsPhotosRepository
import com.edaakyil.app.flags.data.network.IMarsPhotosApiService
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit

interface IAppContainer {
    val marsPhotosRepository: IMarsPhotosRepository
}

class DefaultAppContainer : IAppContainer {
    // for the base URL for the web service
    private val baseUrl = "https://android-kotlin-fun-mars-server.appspot.com"

    private val json = Json {
        ignoreUnknownKeys = true
    }

    // a Retrofit builder that builds and creates a Retrofit object
    private val retrofit = Retrofit.Builder()
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .baseUrl(baseUrl)
        .build()  // to create the Retrofit object

    // initialize the Retrofit service
    // The private modifier is added because variable retrofitService is only used inside the class
    // by property marsPhotosRepository, so it does not need to be accessible outside the class.
    private val retrofitService: IMarsPhotosApiService by lazy {
        retrofit.create(IMarsPhotosApiService::class.java)
    }

    override val marsPhotosRepository: IMarsPhotosRepository by lazy {
        NetworkMarsPhotosRepository(retrofitService)
    }
}