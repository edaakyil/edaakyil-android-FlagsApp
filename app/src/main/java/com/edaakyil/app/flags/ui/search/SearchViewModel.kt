package com.edaakyil.app.flags.ui.search

import android.speech.tts.TextToSpeech
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.edaakyil.app.flags.data.BookmarkRepository
import com.edaakyil.app.flags.data.SearchRepository
import com.edaakyil.app.flags.model.Country
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

sealed interface SearchUiState {
    data object Idle : SearchUiState
    data object Error : SearchUiState
    data object Loading : SearchUiState
    data class NotFound(val query: String) : SearchUiState
    data class Success(val results: List<Country>) : SearchUiState
}

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val searchRepository: SearchRepository,
    private val bookmarkRepository: BookmarkRepository
) : ViewModel() {

    private var searchJob: Job? = null

    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query.asStateFlow()

    val bookmarkedCountryCodes: StateFlow<Set<String>> = bookmarkRepository
        .observeBookmarkedCountryCodes()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptySet()
        )

    var uiState: SearchUiState by mutableStateOf(SearchUiState.Idle)
        private set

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
                    SearchUiState.NotFound(trimmed)
            }
            .onFailure {
                uiState = SearchUiState.Error
            }
    }

    fun isBookmarked(alpha3: String): Boolean = alpha3 in bookmarkedCountryCodes.value

    fun observeIsBookmarked(alpha3: String): StateFlow<Boolean> {
        val normalized = alpha3.trim().uppercase()
        return bookmarkedCountryCodes
            .map { codes -> normalized in codes }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = normalized in bookmarkedCountryCodes.value
            )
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




