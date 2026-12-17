package com.edaakyil.app.flags.ui.details

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.edaakyil.app.flags.data.ContinentRepository
import com.edaakyil.app.flags.data.CountryRepository
import com.edaakyil.app.flags.model.Country
import com.edaakyil.app.flags.ui.navigation.QuizDestination
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class DetailsViewModel @Inject constructor(
    handle: SavedStateHandle,
    continentRepository: ContinentRepository,
    private val countryRepository: CountryRepository,
) : ViewModel() {
    private val continentCode: String = checkNotNull(handle[QuizDestination.continentCodeArg])
    private val continentName = continentRepository.getNameByCode(continentCode)!!
    private val countries: List<Country> = countryRepository.getCountriesByContinentCode(continentCode)

    private val _uiState = MutableStateFlow(DetailsUiState(continentName, countries))
    val uiState: StateFlow<DetailsUiState> = _uiState.asStateFlow()

    private var selectedCountryCode by mutableStateOf<String?>(null)

    fun openDetailsDialog(code: String) {
        selectedCountryCode = code

        _uiState.update { currentState ->
            currentState.copy(
                selectedCountry = countryRepository.getCountryByCode(code),
                isDialogOpen = true
            )
        }
    }

    fun closeDetailsDialog() {
        selectedCountryCode = null

        _uiState.update { currentSate ->
            currentSate.copy(
                selectedCountry = null,
                isDialogOpen = false
            )
        }
    }
}