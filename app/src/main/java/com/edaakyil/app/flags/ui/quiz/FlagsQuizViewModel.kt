package com.edaakyil.app.flags.ui.quiz

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.edaakyil.app.flags.data.CountryRepository
import com.edaakyil.app.flags.data.SCORE_INCREASE
import com.edaakyil.app.flags.model.Country
import com.edaakyil.app.flags.ui.navigation.QuizDestination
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
    handle: SavedStateHandle,
    countryRepository: CountryRepository
) : ViewModel() {
    private val continentCode: String = checkNotNull(handle[QuizDestination.continentCodeArg])
    private val countries = countryRepository.getCountriesByContinentCode(continentCode)

    private lateinit var selectedCountry: Country
    private var correctOptionIndex: Int? = null
    private var usedCountries: MutableSet<Country> = mutableSetOf()
    var userSelectedOptionIndex by mutableStateOf<Int?>(null)
        private set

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

    /**
     * Picks a new currentCountry and currentOptions and updates UiState according to
     * current quiz state.
     */
    private fun updateQuizState() {
        _uiState.update { currentState ->
            if (usedCountries.size == countries.size) {
                currentState.copy(
                    isGameOver = true,
                    isAnswerWrong = true
                )
            } else {
                val newCountry = pickRandomCountry()
                val newOptions = getOptions(newCountry)

                currentState.copy(
                    isAnswerWrong = true,
                    currentCountry = newCountry,
                    currentOptions = newOptions,
                    currentQuestionNumber = currentState.currentQuestionNumber.inc()
                )
            }
        }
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
        userSelectedOptionIndex = selectedOptionIndex
    }

    /**
     * Checks if the user's guess is correct.
     * Increases the score accordingly.
     */
    fun checkUserGuess() {
        _uiState.update { currentState ->
            if (userSelectedOptionIndex == correctOptionIndex) {
                val updatedScore = _uiState.value.score.plus(SCORE_INCREASE)
                currentState.copy(score = updatedScore, isAnswerWrong = false)
            } else {
                currentState.copy(isAnswerWrong = true)
            }
        }
    }

    fun continueToNextQuestion() {
        updateQuizState() //!!!

        updateUserAnswer(null)
    }

    /** Skip to next flag */
    fun skipFlag() {
        updateQuizState()

        // Reset user guess
        updateUserAnswer(null)
    }
}