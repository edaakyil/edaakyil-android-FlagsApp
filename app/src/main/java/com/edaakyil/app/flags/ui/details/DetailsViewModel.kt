package com.edaakyil.app.flags.ui.details

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.edaakyil.app.flags.data.ContinentRepository
import com.edaakyil.app.flags.data.ICountryRepository
import com.edaakyil.app.flags.ui.navigation.DetailsRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailsViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val continentRepository: ContinentRepository,
    private val countryRepository: ICountryRepository,
) : ViewModel() {
    private val route = savedStateHandle.toRoute<DetailsRoute>()
    private val continentCode: String = route.continentCode

    private val _uiState = MutableStateFlow(DetailsUiState(isLoading = true))
    val uiState: StateFlow<DetailsUiState> = _uiState.asStateFlow()

    init {
        loadDetails()
    }

    private fun loadDetails() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)

            runCatching {
                coroutineScope {
                    val continentNameDeferred = async {
                        continentRepository.getNameByCode(continentCode)
                    }

                    val countriesDeferred = async {
                        countryRepository.getCountriesByContinentCode(continentCode)
                    }

                    continentNameDeferred.await() to countriesDeferred.await()
                }
            }.onSuccess { (continentName, countries) ->
                _uiState.value = DetailsUiState(
                    continentName = continentName ?: "",
                    countries = countries,
                    isLoading = false,
                    errorMessage = null
                )
            }.onFailure { throwable ->
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = throwable.message ?: "Details could not be loaded."
                )
            }
        }
    }

    fun openDetailsDialog(code: String) {
        viewModelScope.launch {
            val country = countryRepository.getCountryByCode(code)

            _uiState.update { currentState ->
                currentState.copy(
                    selectedCountry = country,
                    openDialog = true
                )
            }
        }
    }

    fun closeDetailsDialog() {
        _uiState.update { currentSate ->
            currentSate.copy(
                selectedCountry = null,
                openDialog = false
            )
        }
    }
}