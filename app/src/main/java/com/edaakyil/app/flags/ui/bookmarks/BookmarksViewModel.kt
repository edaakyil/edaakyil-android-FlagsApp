package com.edaakyil.app.flags.ui.bookmarks

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.edaakyil.app.flags.data.BookmarkRepository
import com.edaakyil.app.flags.data.ContinentRepository
import com.edaakyil.app.flags.data.CountryRepository
import com.edaakyil.app.flags.model.Country
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

private sealed interface CountriesLoadResult {
    data class Success(val countries: List<Country>) : CountriesLoadResult
    data class Failure(val throwable: Throwable) : CountriesLoadResult
}

data class BookmarkedCountryUi(
    val country: Country,
    val continentName: String
)

sealed interface BookmarksUiState {
    data object Empty : BookmarksUiState
    data object Loading : BookmarksUiState
    data class Error(val message: String? = null) : BookmarksUiState
    data class Success(val items: List<BookmarkedCountryUi>) : BookmarksUiState
}

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class BookmarksViewModel @Inject constructor(
    private val countryRepository: CountryRepository,
    private val continentRepository: ContinentRepository,
    private val bookmarkRepository: BookmarkRepository
) : ViewModel() {

    private val refreshTrigger = MutableStateFlow(0)

    /*private val continentOrder: Map<String, Int> = continentRepository.continents
        .mapIndexed { index, continent -> continent.code.trim().uppercase() to index }
        .toMap()*/

    /*private val continentOrder: Map<String, Int> = continentRepository.continents
        .mapIndexed { index, continent ->
            continent.code.trim().uppercase() to -index
        }
        .toMap()*/

    private val countriesResultFlow = refreshTrigger
        .flatMapLatest {
            flow<CountriesLoadResult> {
                val countries = countryRepository.getAllCountries()
                emit(CountriesLoadResult.Success(countries))
            }
                .catch { throwable ->
                    emit(CountriesLoadResult.Failure(throwable))
                }
                .flowOn(Dispatchers.IO)
        }

    val uiState: StateFlow<BookmarksUiState> = combine(
        countriesResultFlow,
        bookmarkRepository.observeBookmarkedCountryCodes()
    ) { loadResult, bookmarkedCountryCodes ->
        when (loadResult) {
            is CountriesLoadResult.Failure -> {
                BookmarksUiState.Error(message = loadResult.throwable.localizedMessage)
            }

            is CountriesLoadResult.Success -> {
                val bookmarkedItems = loadResult.countries
                    .filter { country ->
                        country.codes.alpha3.trim().uppercase() in bookmarkedCountryCodes
                    }
                    .map { country ->
                        val continentCode = country.continentCode.trim().uppercase()
                        val continentName = continentRepository.getNameByCode(continentCode)
                            ?: continentCode

                        BookmarkedCountryUi(
                            country = country,
                            continentName = continentName
                        )
                    }

                /*val sortedItems = bookmarkedItems.sortedWith(
                    compareBy<BookmarkedCountryUi> { item ->
                        continentOrder[item.country.continentCode.trim().uppercase()] ?: Int.MAX_VALUE
                    }.thenBy { item ->
                        item.country.names.common.lowercase()
                    }
                )*/

                val sortedItems = bookmarkedItems.sortedWith(
                    compareBy<BookmarkedCountryUi> { item ->
                        item.continentName.lowercase()
                    }.thenBy { item ->
                        item.country.names.common.lowercase()
                    }
                )

                if (sortedItems.isEmpty()) {
                    BookmarksUiState.Empty
                } else {
                    BookmarksUiState.Success(items = sortedItems)
                }
            }
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = BookmarksUiState.Loading
    )

    fun retry() {
        refreshTrigger.value += 1
    }

    fun toggleBookmark(alpha3: String) {
        viewModelScope.launch {
            bookmarkRepository.toggleBookmark(alpha3)
        }
    }
}