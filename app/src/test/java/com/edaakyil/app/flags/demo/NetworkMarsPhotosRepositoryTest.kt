package com.edaakyil.app.flags.demo

import com.edaakyil.app.flags.data.NetworkMarsPhotosRepository
import com.edaakyil.app.flags.demo.fake.FakeDataSource
import com.edaakyil.app.flags.demo.fake.FakeMarsPhotosApiService
import kotlinx.coroutines.test.runTest
import org.junit.Assert
import org.junit.Test

class NetworkMarsPhotosRepositoryTest {
    @Test
    fun networkMarsPhotosRepository_getMarsPhotos_verifyPhotoList() = runTest {
        val repository = NetworkMarsPhotosRepository(marsApiService = FakeMarsPhotosApiService())

        Assert.assertEquals(FakeDataSource.photosList, repository.getMarsPhotos())
    }
}