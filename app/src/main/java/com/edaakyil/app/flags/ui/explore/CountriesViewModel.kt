package com.edaakyil.app.flags.ui.explore

import android.speech.tts.TextToSpeech
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.edaakyil.app.flags.data.ContinentRepository
import com.edaakyil.app.flags.data.BookmarkRepository
import com.edaakyil.app.flags.data.CountryRepository
import com.edaakyil.app.flags.ui.navigation.CountriesRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CountriesViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val countryRepository: CountryRepository,
    private val continentRepository: ContinentRepository,
    private val bookmarkRepository: BookmarkRepository
) : ViewModel() {
    private val route = savedStateHandle.toRoute<CountriesRoute>()
    private val continentCode: String = route.continentCode

    private val _uiState = MutableStateFlow(CountriesUiState(isLoading = true))
    val uiState: StateFlow<CountriesUiState> = _uiState.asStateFlow()

    init {
        loadDetails()
        observeBookmarks()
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
                _uiState.update {
                    it.copy(
                        continentName = continentName ?: "",
                        countries = countries,
                        isLoading = false,
                        errorMessage = null
                    )
                }
            }.onFailure { throwable ->
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = throwable.message ?: "Details could not be loaded."
                )
            }
        }
    }

    private fun observeBookmarks() {
        viewModelScope.launch {
            bookmarkRepository.observeBookmarkedCountryCodes()
                .collect { codes ->
                    _uiState.update { currentState ->
                        currentState.copy(bookmarkedCountryCodes = codes)
                    }
                }
        }
    }

    fun observeIsBookmarked(alpha3: String): StateFlow<Boolean> {
        val normalized = alpha3.trim().uppercase()
        return _uiState
            .map { state -> normalized in state.bookmarkedCountryCodes }
            .distinctUntilChanged()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = normalized in _uiState.value.bookmarkedCountryCodes
            )
    }

    fun isBookmarked(alpha3: String): Boolean = alpha3 in _uiState.value.bookmarkedCountryCodes

    fun closeDetailsDialog() {
        _uiState.update { currentSate ->
            currentSate.copy(
                selectedCountry = null,
                openDialog = false
            )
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

    fun toggleBookmark(alpha3: String) {
        viewModelScope.launch {
            bookmarkRepository.toggleBookmark(alpha3)
        }
    }

    fun readText(text: String, tts: TextToSpeech?) {
        tts?.speak(
            text,
            TextToSpeech.QUEUE_FLUSH,
            null,
            text
        )
    }
}