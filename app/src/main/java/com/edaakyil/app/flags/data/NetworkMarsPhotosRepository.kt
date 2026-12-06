package com.edaakyil.app.flags.data

import com.edaakyil.app.flags.data.network.IMarsPhotosApiService
import com.edaakyil.app.flags.model.MarsPhoto
import javax.inject.Inject

class NetworkMarsPhotosRepository @Inject constructor(
    private val marsApiService: IMarsPhotosApiService
) : IMarsPhotosRepository {
    /**
     * Fetches list of MarsPhoto from marsApiService
     *
     * This function returns the data from calling IMarsApiService.getPhotos().
     */
    override suspend fun getMarsPhotos(): List<MarsPhoto> {
        // to retrieve data from marsApiService
        return marsApiService.getPhotos()
    }
}