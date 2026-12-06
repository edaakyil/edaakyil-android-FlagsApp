package com.edaakyil.app.flags.data.network

import com.edaakyil.app.flags.model.MarsPhoto
import retrofit2.http.GET

// This interface defines how Retrofit talks to the web server using HTTP requests
interface IMarsPhotosApiService {
    // This function gets the response string from the web service
    // @GET annotation tells Retrofit that this is a GET request
    @GET("photos")
    suspend fun getPhotos(): List<MarsPhoto>
}