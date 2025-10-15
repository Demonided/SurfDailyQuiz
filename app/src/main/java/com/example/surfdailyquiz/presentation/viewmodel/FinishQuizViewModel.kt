package com.example.surfdailyquiz.presentation.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.surfdailyquiz.data.local.database.QuizWithAnswers
import com.example.surfdailyquiz.domain.usecase.QuizDbRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FinishQuizViewModel @Inject constructor(
    private val repository: QuizDbRepository
) : ViewModel() {

    private val _quizResult = mutableStateOf<QuizWithAnswers?>(null)
    val quizResult: State<QuizWithAnswers?> = _quizResult

    fun loadQuizResult(quizId: Int?) {
        viewModelScope.launch {
            _quizResult.value = repository.getQuizWithAnswers(quizId)
        }
    }
}