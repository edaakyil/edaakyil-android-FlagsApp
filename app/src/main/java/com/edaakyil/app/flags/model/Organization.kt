package com.edaakyil.app.flags.model

import com.edaakyil.app.flags.data.ASSET_IMAGES_ROOT
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// Flags of the World (Flags of international organizations)
@Serializable
data class Organization(
    val code: String,
    val name: String,
    @SerialName("countries_codes")
    val countriesCodes: List<String>
)

val Organization.flagUri: String
    get() = "$ASSET_IMAGES_ROOT/organizations/${code.lowercase()}.webp"