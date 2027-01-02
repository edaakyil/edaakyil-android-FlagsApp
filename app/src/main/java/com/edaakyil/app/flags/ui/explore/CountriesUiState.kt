package com.edaakyil.app.flags.ui.explore

import com.edaakyil.app.flags.model.Country

data class CountriesUiState(
    val continentName: String = "",
    val countries: List<Country> = emptyList(),
    val selectedCountry: Country? = null,
    val openDialog: Boolean = false,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val bookmarkedCountryCodes: Set<String> = emptySet()
) {
    val isEmpty: Boolean
        get() = !isLoading && errorMessage == null && countries.isEmpty()
}