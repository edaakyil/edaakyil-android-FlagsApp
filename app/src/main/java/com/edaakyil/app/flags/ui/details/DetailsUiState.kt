package com.edaakyil.app.flags.ui.details

import com.edaakyil.app.flags.model.Country

data class DetailsUiState(
    val continentName: String,
    val countries: List<Country>,
    val selectedCountry: Country? = null,
    val isDialogOpen: Boolean = false
)