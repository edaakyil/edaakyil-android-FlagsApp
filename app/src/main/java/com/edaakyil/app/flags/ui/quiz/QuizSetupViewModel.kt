package com.edaakyil.app.flags.ui.quiz

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.edaakyil.app.flags.data.ContinentRepository
import com.edaakyil.app.flags.model.Continent
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class QuizSetupViewModel @Inject constructor(
    continentRepository: ContinentRepository
) : ViewModel() {
    val continentsList: List<Continent> = continentRepository.continents
    var currentContinentIndex by mutableIntStateOf(0)
        private set
    var currentContinent by mutableStateOf(continentsList[currentContinentIndex])
        private set

    fun onNextButtonClicked() {
        if (currentContinentIndex < continentsList.lastIndex) {
            currentContinentIndex++
            updateContinent(currentContinentIndex)
        } else {
            currentContinentIndex = 0
            updateContinent(currentContinentIndex)
        }
    }

    fun onPreviousButtonClicked() {
        if (currentContinentIndex > 0) {
            currentContinentIndex--
            updateContinent(currentContinentIndex)
        } else {
            currentContinentIndex = continentsList.lastIndex
            updateContinent(currentContinentIndex)
        }
    }

    private fun updateContinent(index: Int) {
        currentContinent = continentsList[index]
    }
}