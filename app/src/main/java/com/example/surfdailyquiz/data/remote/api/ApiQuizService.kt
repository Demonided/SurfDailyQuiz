package com.example.surfdailyquiz.data.remote.api

import com.example.surfdailyquiz.domain.models.CategoryResponse
import com.example.surfdailyquiz.domain.models.QuestionResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiQuizService {

    @GET("api.php?amount=5")
    suspend fun getQuestions(): QuestionResponse

    @GET("api_category.php")
    suspend fun getCategories(): CategoryResponse

    @GET("api.php?amount=5")
    suspend fun getQuestionsByCategory(
        @Query("category") category: Int?,
        @Query("difficulty") difficulty: String?,
    ): QuestionResponse
}