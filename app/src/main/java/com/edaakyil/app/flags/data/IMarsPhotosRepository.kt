package com.edaakyil.app.flags.data

import com.edaakyil.app.flags.model.MarsPhoto

interface MarsPhotosRepository {
    suspend fun getMarsPhotos(): List<MarsPhoto>
}