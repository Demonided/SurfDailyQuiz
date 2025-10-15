package com.example.surfdailyquiz.presentation.ui.screen

import android.util.Log
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.toSize
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.surfdailyquiz.R
import com.example.surfdailyquiz.data.local.database.QuizWithAnswers
import com.example.surfdailyquiz.data.local.database.entity.QuizResultEntity
import com.example.surfdailyquiz.data.local.database.entity.QuizTaskResultEntity
import com.example.surfdailyquiz.data.remote.model.QuizCardSize
import com.example.surfdailyquiz.presentation.ui.component.EmptyHistoryQuiz
import com.example.surfdailyquiz.presentation.ui.component.HistoryQuizStep
import com.example.surfdailyquiz.presentation.ui.result.HistoryUiState
import com.example.surfdailyquiz.presentation.ui.theme.SurfDailyQuizTheme
import com.example.surfdailyquiz.presentation.viewmodel.HistoryViewModel
import com.example.surfdailyquiz.utils.formatDate
import com.example.surfdailyquiz.utils.formatTime

@Composable
fun HistoryScreenComponent(
    viewModel: HistoryViewModel = hiltViewModel(),
    onClick: () -> Unit,
    onClickCurrentQuiz: (QuizWithAnswers) -> Unit
) {
    val uiState by viewModel.uiHistoryState

    Log.d("MyLog", "uiState = $uiState")

    HistoryScreenContent(
        uiState = uiState,
        onClickNewQuiz = onClick,
        onClickCurrentQuiz = onClickCurrentQuiz,
        onDeleteClick = {
            viewModel.deleteQuiz(it)
        }
    )
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun HistoryScreenContent(
    uiState: HistoryUiState,
    onClickNewQuiz: () -> Unit,
    onClickCurrentQuiz: (QuizWithAnswers) -> Unit,
    onDeleteClick: (QuizWithAnswers) -> Unit,
    modifier: Modifier = Modifier,
) {
    var selectionQuiz by remember { mutableStateOf<QuizWithAnswers?>(null) }
    var selectionSize by remember { mutableStateOf<QuizCardSize?>(null) }

    when (uiState) {
        is HistoryUiState.Empty -> {
            Box(modifier = modifier.fillMaxSize()) {
                Text(
                    text = "История",
                    style = SurfDailyQuizTheme.typography.interBlack.copy(
                        fontSize = 32.sp,
                        color = SurfDailyQuizTheme.colors.white
                    ),
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .padding(top = 86.dp)
                )
                EmptyHistoryQuiz(
                    onClick = onClickNewQuiz,
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .padding(top = 160.dp)
                        .padding(horizontal = 20.dp),
                )
                Image(
                    painter = painterResource(R.drawable.vector),
                    contentDescription = null,
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 80.dp)
                )
            }
        }

        is HistoryUiState.Success -> {
            val quizList = uiState.history.filter { it.answers.size == 5 }

            val chipWidth = 230.dp
            val chipHeight = 48.dp
            val chipRadius = 12.dp
            val chipGap = 7.dp

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp)
            ) {
                Text(
                    text = "История",
                    style = SurfDailyQuizTheme.typography.interBlack.copy(
                        fontSize = 32.sp,
                        color = SurfDailyQuizTheme.colors.white
                    ),
                    modifier = Modifier
                        .padding(top = 86.dp, bottom = 40.dp)
                )

                LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    itemsIndexed(
                        items = quizList,
                        key = { _, quiz -> quiz.quiz.id }
                    ) { index, quiz ->
                        HistoryQuizStep(
                            correctAnswers = quiz.quiz.countCorrect,
                            date = formatDate(quiz.quiz.time),
                            time = formatTime(quiz.quiz.time),
                            size = quiz.answers.size,
                            index = index,
                            modifier = Modifier
                                .onGloballyPositioned { cords ->
                                    if (selectionQuiz?.quiz?.id == quiz.quiz.id) {
                                        val positionInRoot = cords.positionInRoot()
                                        val size = cords.size
                                        selectionSize =
                                            QuizCardSize(
                                                offset = Offset(
                                                    positionInRoot.x,
                                                    positionInRoot.y - 60f
                                                ),
                                                size = size
                                            )
                                    }
                                },
                            onClick = { onClickCurrentQuiz(quiz) },
                            onLongClick = { bounds ->
                                selectionQuiz = quiz
                                selectionSize = bounds
                            }
                        )
                    }
                }
            }

            val targetQuiz = selectionQuiz
            val targetSize = selectionSize

            val holeTopLeft = selectionSize?.offset ?: Offset.Zero
            val holeSize = selectionSize?.size?.toSize() ?: Size.Zero

            if (targetSize != null && targetQuiz != null) {
                var corner = 40.dp
                val radiusPx = with(LocalDensity.current) { corner.toPx() }

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer { compositingStrategy = CompositingStrategy.Offscreen }
                        .drawWithContent {
                            drawContent()
                            drawRect(Color.Black.copy(alpha = 0.45f))
                            drawRoundRect(
                                color = Color.Transparent,
                                topLeft = holeTopLeft,
                                size = holeSize,
                                cornerRadius = CornerRadius(radiusPx, radiusPx),
                                blendMode = BlendMode.Src
                            )
                        }
                        .combinedClickable(
                            onClick = { selectionSize = null; selectionQuiz = null },
                            onLongClick = {}
                        )
                )
            }

            val chipWpx = with(LocalDensity.current) { chipWidth.toPx().toInt() }
            val chipHpx = with(LocalDensity.current) { chipHeight.toPx().toInt() }
            val gapPx = with(LocalDensity.current) { chipGap.toPx().toInt() }

            val chipX = selectionSize?.let {
                (holeTopLeft.x + it.size.width - chipWpx).toInt()
            } ?: 0
            val chipY = selectionSize?.let {
                (holeTopLeft.y - chipHpx - gapPx).toInt()
            } ?: 0

            if (selectionQuiz != null && selectionSize != null) {
                Surface(
                    shape = RoundedCornerShape(chipRadius),
                    color = SurfDailyQuizTheme.colors.white,
                    shadowElevation = 8.dp,
                    modifier = Modifier
                        .offset { IntOffset(chipX, chipY) }
                        .size(chipWidth, chipHeight)
                        .combinedClickable(
                            onClick = {
                                selectionQuiz?.let { quiz ->
                                    onDeleteClick(quiz)
                                }

                                selectionSize = null
                                selectionQuiz = null
                            }
                        )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Delete,
                            contentDescription = "Удалить",
                            tint = SurfDailyQuizTheme.colors.black
                        )
                        Spacer(Modifier.width(12.dp))
                        Text(
                            text = "Удалить",
                            style = MaterialTheme.typography.titleMedium,
                            color = SurfDailyQuizTheme.colors.black
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HistoryScreenPreviewEmpty() {
    SurfDailyQuizTheme {
        Column {
            Surface(color = SurfDailyQuizTheme.colors.blueLight) {
                HistoryScreenContent(
                    onClickNewQuiz = {},
                    onDeleteClick = {},
                    onClickCurrentQuiz = {},
                    uiState = HistoryUiState.Empty
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HistoryScreenPreviewSuccess() {
    SurfDailyQuizTheme {
        Column {
            Surface(color = SurfDailyQuizTheme.colors.blueLight) {
                HistoryScreenContent(
                    onClickNewQuiz = {},
                    onDeleteClick = {},
                    onClickCurrentQuiz = {},
                    uiState = HistoryUiState.Success(
                        generateFakeQuizWithAnswersList()
                    )
                )
            }
        }
    }
}

fun generateFakeQuizWithAnswersList(): List<QuizWithAnswers> {
    return List(5) { index ->
        val quiz = QuizResultEntity(
            id = index,
            data = "2025-08-0${index + 1}",
            time = System.currentTimeMillis() - index * 100000,
            countCorrect = (1..5).random(),
            category = "General Knowledge",
            difficulty = "medium"
        )

        val answers = List(5) { answerIndex ->
            QuizTaskResultEntity(
                id = answerIndex + 1,
                quizResultId = quiz.id,
                question = "Question ${answerIndex + 1}",
                correctedAnswer = "Correct Answer ${answerIndex + 1}",
                selectedAnswer = "Selected Answer ${answerIndex + 1}",
                incorrectAnswers = listOf("Wrong 1", "Wrong 2", "Wrong 3"),
                isCorrect = (0..1).random() == 1,
            )
        }

        QuizWithAnswers(quiz = quiz, answers = answers)
    }
}
