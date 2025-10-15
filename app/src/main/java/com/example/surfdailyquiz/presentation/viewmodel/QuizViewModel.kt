package com.example.surfdailyquiz.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.surfdailyquiz.data.local.database.QuizWithAnswers
import com.example.surfdailyquiz.data.local.database.entity.QuizResultEntity
import com.example.surfdailyquiz.data.local.database.entity.QuizTaskResultEntity
import com.example.surfdailyquiz.data.local.entities.QuizSharedManager
import com.example.surfdailyquiz.domain.models.Question
import com.example.surfdailyquiz.domain.usecase.QuizDbRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
class QuizViewModel @Inject constructor(
    private val sharedManager: QuizSharedManager,
    private val repositoryDb: QuizDbRepository
) : ViewModel() {
    var questions: List<Question> by mutableStateOf(emptyList())
        private set

    var cashedAnswers: MutableList<QuizTaskResultEntity> = mutableListOf()
        private set

    var lastQuiz: QuizWithAnswers? by mutableStateOf(null)
        private set

    init {
        viewModelScope.launch {
            sharedManager.questionFlow.collect {
                questions = it
            }
        }
        sharedManager.refreshFlowPrefs()
        fetchLastQuiz()
    }

    fun saveAnswer(question: Question, selected: String) {
        cashedAnswers.removeAll { it.question == question.question }
        cashedAnswers.add(
            QuizTaskResultEntity(
                quizResultId = 0,
                question = question.question,
                correctedAnswer = question.correctAnswer,
                selectedAnswer = selected,
                incorrectAnswers = question.incorrectAnswers,
                isCorrect = question.correctAnswer == selected
            )
        )
    }

    fun saveResultDb(
        category: String,
        difficulty: String,
    ) {
        viewModelScope.launch {
            val correctCount = cashedAnswers.count { it.correctedAnswer == it.selectedAnswer }

            val quizEntity = QuizResultEntity(
                data = System.currentTimeMillis().toString(),
                time = System.currentTimeMillis(),
                countCorrect = correctCount,
                category = category,
                difficulty = difficulty
            )

            repositoryDb.insertQuizWithAnswers(quizEntity, cashedAnswers)
        }
    }

    fun fetchLastQuiz() {
        viewModelScope.launch {
            lastQuiz = repositoryDb.getLastQuizWithAnswers()
        }
    }
}