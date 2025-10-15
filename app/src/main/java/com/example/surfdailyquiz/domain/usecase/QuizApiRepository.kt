package com.example.surfdailyquiz.domain.usecase

import com.example.surfdailyquiz.domain.models.CategoryQuiz
import com.example.surfdailyquiz.domain.models.Question

interface QuizApiRepository {
    suspend fun getQuestions(): List<Question>

    suspend fun getCategories(): List<CategoryQuiz>

    suspend fun getQuestionsByCategory(categoryId: Int?, difficulty: String?): List<Question>
}