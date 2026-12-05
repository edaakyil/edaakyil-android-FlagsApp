package com.edaakyil.app.flags.data

import com.edaakyil.app.flags.model.MarsPhoto

interface IMarsPhotosRepository {
    suspend fun getMarsPhotos(): List<MarsPhoto>
}