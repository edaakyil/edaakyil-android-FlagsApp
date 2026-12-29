package com.edaakyil.app.flags.ui.quiz

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.navigation.toRoute
import com.edaakyil.app.flags.data.CountryRepository
import com.edaakyil.app.flags.data.SCORE_INCREASE
import com.edaakyil.app.flags.model.Country
import com.edaakyil.app.flags.ui.navigation.DetailsRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

/**
 * ViewModel containing the app data and methods to process the data
 */
@HiltViewModel
class FlagsQuizViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    countryRepository: CountryRepository
) : ViewModel() {
    private val route = savedStateHandle.toRoute<DetailsRoute>()
    private val continentCode: String = route.continentCode
    private val countries = countryRepository.getCountriesByContinentCode(continentCode)

    private lateinit var selectedCountry: Country
    private var correctOptionIndex: Int? = null
    private var usedCountries: MutableSet<Country> = mutableSetOf()
    //var userSelectedOptionIndex by mutableStateOf<Int?>(null)
    //    private set

    /** Flags Quiz UI state */
    private val _uiState = MutableStateFlow(
        FlagsQuizUIState(
            currentCountry = pickRandomCountry(),
            totalQuestionCount = countries.size
        )
    )
    val uiState: StateFlow<FlagsQuizUIState> = _uiState.asStateFlow()

    init {
        resetQuiz()
    }

    private fun pickRandomCountry(): Country {
        selectedCountry = countries.random()

        return if (usedCountries.contains(selectedCountry)) {
            pickRandomCountry()
        } else {
            usedCountries.add(selectedCountry)
            selectedCountry
        }
    }

    private fun getOptions(country: Country): List<String> {
        val randomThree = countries
            .filter { it.codes.alpha3 != country.codes.alpha3 }
            .shuffled()
            .take(3)

        val options = (randomThree + country).shuffled()
            .also { correctOptionIndex = it.indexOf(country) }
            .map { it.names.common }

        return options
    }

    /** Re-initializes the quiz data to restart the quiz. */
    fun resetQuiz() {
        usedCountries.clear()
        val country = pickRandomCountry()
        val options = getOptions(country)

        _uiState.value = FlagsQuizUIState(
            currentCountry = country,
            currentOptions = options,
            totalQuestionCount = countries.size
        )
    }

    /** Update the user's guess */
    fun updateUserAnswer(selectedOptionIndex: Int?) {
        _uiState.update { currentState ->
            currentState.copy(
                userSelectedOptionIndex = selectedOptionIndex,
                isAnswerWrong = null,
                isSubmitMessageEnabled = true
            )
        }
    }

    /**
     * Checks if the user's guess is correct.
     * Increases the score accordingly.
     */
    fun checkUserGuess() {
        _uiState.update { currentState ->
            if (_uiState.value.userSelectedOptionIndex == correctOptionIndex) {
                val updatedScore = _uiState.value.score.plus(SCORE_INCREASE)
                currentState.copy(
                    score = updatedScore,
                    isAnswerWrong = false,
                    isSubmitMessageEnabled = false
                )
            } else {
                currentState.copy(isAnswerWrong = true)
            }
        }
    }

    /** Skip to next flag or
     * Picks a new currentCountry and currentOptions and updates UiState according to
     * current quiz state.
     */
    fun skipFlag() {
        _uiState.update { currentState ->
            val newCountry = pickRandomCountry()
            val newOptions = getOptions(newCountry)

            currentState.copy(
                isAnswerWrong = null,
                isSubmitMessageEnabled = false,
                isGameOver = usedCountries.size == countries.size,
                currentCountry = newCountry,
                currentOptions = newOptions,
                currentQuestionNumber = currentState.currentQuestionNumber.inc(),
                userSelectedOptionIndex = null
            )
        }
    }

    fun dismissExitQuizDialog(isQuizEnded: Boolean) {
        _uiState.update { currentState ->
            currentState.copy(
                isQuizEnded = isQuizEnded
            )
        }
    }

    fun onBookmarked() {
        TODO()
    }
}