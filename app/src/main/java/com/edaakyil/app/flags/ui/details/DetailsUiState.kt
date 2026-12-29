package com.edaakyil.app.flags.ui.details

import com.edaakyil.app.flags.model.Country

data class DetailsUiState(
    val continentName: String = "",
    val countries: List<Country> = emptyList(),
    val selectedCountry: Country? = null,
    val openDialog: Boolean = false,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
) {
    val isEmpty: Boolean
        get() = !isLoading && errorMessage == null && countries.isEmpty()
}