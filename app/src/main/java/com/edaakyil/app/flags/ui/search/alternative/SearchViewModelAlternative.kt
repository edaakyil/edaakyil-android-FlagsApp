package com.edaakyil.app.flags.ui.search.alternative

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

@HiltViewModel
class SearchViewModelAlternative @Inject constructor(
    private val searchRepository: ISearchRepository
) : ViewModel() {

    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query.asStateFlow()

    private val _results = MutableStateFlow<List<Country>>(emptyList())
    val results: StateFlow<List<Country>> = _results.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private var searchJob: Job? = null

    fun onQueryChange(newQuery: String) {
        _query.value = newQuery
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            delay(300) // Yazarken gereksiz istekleri azaltır (debounce)
            executeSearch(newQuery)
        }
    }

    fun search(query: String = _query.value) {
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            executeSearch(query)
        }
    }

    private suspend fun executeSearch(rawQuery: String) {
        val trimmed = rawQuery.trim()
        if (trimmed.isEmpty()) {
            _results.value = emptyList()
            _isLoading.value = false
            return
        }

        _isLoading.value = true
        runCatching { searchRepository.searchCountries(trimmed) }
            .onSuccess { _results.value = it }
            .onFailure { _results.value = emptyList() }
        _isLoading.value = false
    }
}