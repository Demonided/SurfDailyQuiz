package com.example.surfdailyquiz.data.repository

import com.example.surfdailyquiz.data.remote.api.ApiQuizService
import com.example.surfdailyquiz.data.remote.model.toMapListQuestion
import com.example.surfdailyquiz.domain.models.CategoryQuiz
import com.example.surfdailyquiz.domain.models.Question
import com.example.surfdailyquiz.domain.usecase.QuizApiRepository
import jakarta.inject.Inject

class QuizApiRepositoryImpl @Inject constructor(
    private val apiQuizService: ApiQuizService
) : QuizApiRepository {

    override suspend fun getQuestions(): List<Question> {
        val response = apiQuizService.getQuestions()
        return response.results.toMapListQuestion<Question>()
    }

    override suspend fun getCategories(): List<CategoryQuiz> {
        val response = apiQuizService.getCategories()
        return response.triviaCategories
    }

    override suspend fun getQuestionsByCategory(
        categoryId: Int?,
        difficulty: String?
    ): List<Question> {
        val response =
            apiQuizService.getQuestionsByCategory(category = categoryId, difficulty = difficulty)
        return response.results.toMapListQuestion<Question>()
    }
}