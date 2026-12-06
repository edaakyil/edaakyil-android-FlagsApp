package com.edaakyil.app.flags.demo.fake

import com.edaakyil.app.flags.data.IMarsPhotosRepository
import com.edaakyil.app.flags.model.MarsPhoto

class FakeNetworkMarsPhotosRepository : IMarsPhotosRepository {
    override suspend fun getMarsPhotos(): List<MarsPhoto> {
        return FakeDataSource.photosList
    }
}