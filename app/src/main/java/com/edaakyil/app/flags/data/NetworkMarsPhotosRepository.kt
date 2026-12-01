package com.edaakyil.app.flags.data

import com.edaakyil.app.flags.data.network.MarsApi
import com.edaakyil.app.flags.model.MarsPhoto

class NetworkMarsPhotosRepository() : MarsPhotosRepository {
    override suspend fun getMarsPhotos(): List<MarsPhoto> {
        return MarsApi.retrofitService.getPhotos()
    }
}