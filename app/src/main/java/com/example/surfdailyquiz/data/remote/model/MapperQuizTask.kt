package com.example.surfdailyquiz.data.remote.model

import com.example.surfdailyquiz.data.local.database.entity.QuizTaskResultEntity
import com.example.surfdailyquiz.domain.models.QuizResult

fun QuizTaskResultEntity.toMapQuizResult(): QuizResult {
    return QuizResult(
        question = this.question,
        selectedAnswer = this.selectedAnswer,
        correctAnswer = this.correctedAnswer,
        incorrectAnswer = this.incorrectAnswers,
        isCorrect = this.isCorrect
    )
}

fun List<QuizTaskResultEntity>.toMapListQuizResult(): List<QuizResult> {
    return this.map { it.toMapQuizResult() }
}