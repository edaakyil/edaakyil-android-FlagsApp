package com.edaakyil.app.flags.ui.quiz

import com.edaakyil.app.flags.model.Country

/**
 * Data class that represents the quiz UI state
 */
data class FlagsQuizUIState(
    val currentCountry: Country,
    val currentOptions: List<String> = emptyList(),
    val totalQuestionCount: Int,
    val currentQuestionNumber: Int = 1,
    val score: Int = 0,
    val isGuessWrong: Boolean = false,
    val isGameOver: Boolean = false
)