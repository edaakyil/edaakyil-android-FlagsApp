package com.edaakyil.app.flags.demo.fake

import com.edaakyil.app.flags.data.network.IMarsApiService
import com.edaakyil.app.flags.model.MarsPhoto

class FakeMarsApiService : IMarsApiService {
    override suspend fun getPhotos(): List<MarsPhoto> {
        return FakeDataSource.photosList
    }
}