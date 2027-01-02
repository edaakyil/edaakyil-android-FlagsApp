package com.edaakyil.app.flags.ui.quiz

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.edaakyil.app.flags.data.BookmarkRepository
import com.edaakyil.app.flags.data.CountryRepository
import com.edaakyil.app.flags.data.SCORE_INCREASE
import com.edaakyil.app.flags.model.Country
import com.edaakyil.app.flags.ui.navigation.QuizRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel containing the app data and methods to process the data
 */
@HiltViewModel
class FlagQuizViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val countryRepository: CountryRepository,
    private val bookmarkRepository: BookmarkRepository
) : ViewModel() {
    private val route = savedStateHandle.toRoute<QuizRoute>()
    private val continentCode: String = route.continentCode

    private var countries: List<Country> = emptyList()
    private var remainingCountries: ArrayDeque<Country> = ArrayDeque()
    private var correctOptionIndex: Int? = null

    /** Flags Quiz UI state */
    private val _uiState = MutableStateFlow(FlagQuizUIState())
    val uiState: StateFlow<FlagQuizUIState> = _uiState.asStateFlow()

    init {
        loadQuiz()
        observeBookmarks()
    }

    private fun loadQuiz() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null, isGameOver = false) }

            runCatching {
                countryRepository.getCountriesByContinentCode(continentCode)
            }.onSuccess { loadedCountries ->
                countries = loadedCountries
                if (countries.isEmpty()) {
                    _uiState.value = FlagQuizUIState(
                        isLoading = false,
                        errorMessage = "Bu kıta için ülke bulunamadı."
                    )

                    return@onSuccess
                }

                remainingCountries = ArrayDeque(countries.shuffled())
                val firstCountry = remainingCountries.removeFirst()
                val options = buildOptions(firstCountry)

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        score = 0,
                        currentCountry = firstCountry,
                        currentOptions = options,
                        totalQuestionCount = countries.size,
                        currentQuestionNumber = 1
                    )
                }
            }.onFailure { throwable ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = throwable.message ?: "Countries could not be loaded."
                    )
                }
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

    private fun buildOptions(country: Country): List<String> {
        val distractors = countries
            .asSequence()
            .filter { it.codes.alpha3 != country.codes.alpha3 }
            .shuffled()
            .take(3)
            .toList()

        val optionsWithCountry = (distractors + country).shuffled()
        correctOptionIndex = optionsWithCountry.indexOfFirst { it.codes.alpha3 == country.codes.alpha3 }
        return optionsWithCountry.map { it.names.common }
    }

    /** Re-initializes the quiz data to restart the quiz. */
    fun resetQuiz() {
        loadQuiz()
    }

    fun isBookmarked(alpha3: String): Boolean = alpha3 in _uiState.value.bookmarkedCountryCodes

    /** Update the user's guess */
    fun updateUserAnswer(selectedOptionIndex: Int?) {
        _uiState.update { currentState ->
            currentState.copy(
                userSelectedOptionIndex = selectedOptionIndex,
                isAnswerWrong = null,
                isSubmitMessageEnabled = selectedOptionIndex != null
            )
        }
    }

    /**
     * Checks if the user's guess is correct.
     * Increases the score accordingly.
     */
    fun checkUserGuess() {
        _uiState.update { currentState ->
            val selected = currentState.userSelectedOptionIndex ?: return@update currentState
            val correct = correctOptionIndex ?: return@update currentState

            if (selected == correct) {
                currentState.copy(
                    score = currentState.score + SCORE_INCREASE,
                    isAnswerWrong = false,
                    isSubmitMessageEnabled = false
                )
            } else {
                currentState.copy(
                    isAnswerWrong = true,
                    isSubmitMessageEnabled = false
                )
            }
        }
    }

    /** Skip to next flag or
     * Picks a new currentCountry and currentOptions and updates UiState according to
     * current quiz state.
     */
    fun skipFlag() {
        _uiState.update { currentState ->
            if (remainingCountries.isEmpty()) {
                return@update currentState.copy(
                    isGameOver = true,
                    isSubmitMessageEnabled = false
                )
            }

            val nextCountry = remainingCountries.removeFirst()
            val options = buildOptions(nextCountry)

            currentState.copy(
                currentCountry = nextCountry,
                currentOptions = options,
                currentQuestionNumber = currentState.currentQuestionNumber + 1,
                userSelectedOptionIndex = null,
                isAnswerWrong = null,
                isSubmitMessageEnabled = false,
                isGameOver = false
            )
        }
    }

    fun dismissExitQuizDialog(isQuizEnded: Boolean) {
        _uiState.update { it.copy(isQuizEnded = isQuizEnded) }
    }

    fun toggleBookmark(alpha3: String) {
        viewModelScope.launch {
            bookmarkRepository.toggleBookmark(alpha3)
        }
    }
}