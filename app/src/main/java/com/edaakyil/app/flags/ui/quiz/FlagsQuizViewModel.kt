package com.edaakyil.app.flags.ui.quiz

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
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
class FlagsQuizViewModel @Inject constructor(
    handle: SavedStateHandle,
    countryRepository: CountryRepository
) : ViewModel() {
    private val continentCode: String = checkNotNull(handle[QuizDestination.continentCodeArg])
    private val countries = countryRepository.getCountriesByContinentCode(continentCode)
    private var usedCountries: MutableSet<Country> = mutableSetOf()
    private lateinit var selectedCountry: Country
    private var currentCorrectOptionIndex by mutableIntStateOf(0)
    var userGuess by mutableStateOf<Int?>(null)
        private set

    /** Flags Quiz UI state */
    private val _uiState = MutableStateFlow(FlagsQuizUIState(currentCountry = pickRandomCountry()))
    val uiState: StateFlow<FlagsQuizUIState> = _uiState.asStateFlow()


    init {
        resetQuiz()
    }

    /** Re-initializes the quiz data to restart the quiz. */
    fun resetQuiz() {
        usedCountries.clear()
        val country = pickRandomCountry()
        val options = getOptions(country)

        _uiState.value = FlagsQuizUIState(
            currentCountry = country,
            currentOptions = options
        )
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
            .also { currentCorrectOptionIndex = it.indexOf(country) }
            .map { it.names.common }

        return options
    }

    private fun updateQuizState(updatedScore: Int) {
        _uiState.update { currentState ->
            if (usedCountries.size == countries.size) {
                currentState.copy(
                    isGameOver = true,
                    isGuessWrong = false,
                    score = updatedScore,
                )
            } else {
                val country = pickRandomCountry()
                val options = getOptions(country)

                currentState.copy(
                    score = updatedScore,
                    currentCountry = country,
                    currentOptions = options,
                    currentFlagCount = currentState.currentFlagCount.inc()
                )
            }
        }
    }

    /** Update the user's guess */
    fun updateUserGuess(guessedCountry: Int?) {
        userGuess = guessedCountry
    }

    /**
     * Checks if the user's guess is correct.
     * Increases the score accordingly.
     */
    fun checkUserGuess() {
        if (userGuess == currentCorrectOptionIndex) {
            val updatedScore = _uiState.value.score.plus(10)
            updateQuizState(updatedScore)
        } else {
            _uiState.update { currentState ->
                currentState.copy(isGuessWrong = true)
            }
        }

        updateUserGuess(null)
    }

    /** Skip to next flag */
    fun skipFlag() {
        updateQuizState(_uiState.value.score)
        updateUserGuess(null)
    }
}