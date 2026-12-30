package com.edaakyil.app.flags.ui.quiz

import com.edaakyil.app.flags.model.Country

/**
 * Data class that represents the quiz UI state
 */
data class FlagsQuizUIState(
    val score: Int = 0,
    val currentCountry: Country? = null,
    val currentOptions: List<String> = emptyList(),
    val totalQuestionCount: Int = 0,
    val currentQuestionNumber: Int = 1,
    val userSelectedOptionIndex: Int? = null,
    val isAnswerWrong: Boolean? = null,
    val isGameOver: Boolean = false,
    val isSubmitMessageEnabled: Boolean = false,
    val isBookmarked: Boolean = false,
    val isQuizEnded: Boolean = false,
    val isLoading: Boolean = true,
    val errorMessage: String? = null
)