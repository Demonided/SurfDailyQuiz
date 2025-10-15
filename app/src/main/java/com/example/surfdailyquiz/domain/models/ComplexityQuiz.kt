package com.example.surfdailyquiz.domain.models

data class ComplexityQuiz(
    val displayName: String,
    val value: String
)

val defaultComplexity = listOf(
    ComplexityQuiz("Высокая", "hard"),
    ComplexityQuiz("Средняя", "medium"),
    ComplexityQuiz("Низкая", "easy"),
)
