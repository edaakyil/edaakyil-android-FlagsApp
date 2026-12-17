package com.edaakyil.app.flags.model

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