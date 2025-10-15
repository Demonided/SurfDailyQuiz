package com.example.surfdailyquiz.domain.models

import com.google.gson.annotations.SerializedName

data class CategoryResponse(
    @SerializedName("trivia_categories")
    val triviaCategories: List<CategoryQuiz>
)