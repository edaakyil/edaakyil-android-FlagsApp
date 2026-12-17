package com.edaakyil.app.flags.model

import kotlinx.serialization.Serializable

@Serializable
data class DataFile<T>(
    val schemaVersion: Int,
    val data: List<T>
)