package com.edaakyil.app.flags.data

import com.edaakyil.app.flags.data.network.IMarsApiService
import com.edaakyil.app.flags.model.MarsPhoto

class NetworkMarsPhotosRepository(
    private val marsApiService: IMarsApiService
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