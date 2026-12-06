package com.edaakyil.app.flags.demo.fake

import com.edaakyil.app.flags.data.network.IMarsPhotosApiService
import com.edaakyil.app.flags.model.MarsPhoto

class FakeMarsPhotosApiService : IMarsPhotosApiService {
    override suspend fun getPhotos(): List<MarsPhoto> {
        return FakeDataSource.photosList
    }
}