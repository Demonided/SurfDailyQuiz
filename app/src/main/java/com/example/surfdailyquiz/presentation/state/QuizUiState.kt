package com.example.surfdailyquiz.presentation.state

import com.example.surfdailyquiz.domain.models.CategoryQuiz
import com.example.surfdailyquiz.domain.models.ComplexityQuiz
import com.example.surfdailyquiz.domain.models.Question
import com.example.surfdailyquiz.domain.models.defaultComplexity

sealed class QuizUiState {
    object Idle : QuizUiState()
    object Loading : QuizUiState()
    data class Preparing(
        val categories: List<CategoryQuiz>,
        val complexity: List<ComplexityQuiz> = defaultComplexity,
        val categorySelected: CategoryQuiz? = null,
        val complexitySelected: ComplexityQuiz? = null
    ) : QuizUiState()
    data class Success(val questions: List<Question>) : QuizUiState()
    data class Error(val message: String) : QuizUiState()
}