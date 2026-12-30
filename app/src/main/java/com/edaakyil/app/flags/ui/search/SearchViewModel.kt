package com.edaakyil.app.flags.ui.search

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.edaakyil.app.flags.data.ISearchRepository
import com.edaakyil.app.flags.model.Country
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

sealed interface SearchUiState {
    data object Idle : SearchUiState
    data object Error : SearchUiState
    data object Loading : SearchUiState
    data class NotFount(val query: String) : SearchUiState
    data class Success(val results: List<Country>) : SearchUiState
}

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val searchRepository: ISearchRepository
) : ViewModel() {

    var uiState: SearchUiState by mutableStateOf(SearchUiState.Idle)
        private set

    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query.asStateFlow()

    private var searchJob: Job? = null

    private suspend fun executeSearch(rawQuery: String) {
        val trimmed = rawQuery.trim()
        if (trimmed.isEmpty()) {
            uiState = SearchUiState.Idle
            return
        }

        uiState = SearchUiState.Loading
        runCatching { searchRepository.searchCountries(trimmed) }
            .onSuccess {
                uiState = if (it.isNotEmpty())
                    SearchUiState.Success(it)
                else
                    SearchUiState.NotFount(trimmed)
            }
            .onFailure {
                uiState = SearchUiState.Error
            }
    }

    fun onQueryChange(newQuery: String) {
        _query.value = newQuery
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            delay(300.milliseconds)  // for debounce
            executeSearch(newQuery)
        }
    }

    fun search(query: String = _query.value) {
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            executeSearch(query)
        }
    }

    fun clearInput() {
        _query.value = ""
        searchJob?.cancel()
        uiState = SearchUiState.Idle
    }

}




