package com.example.surfdailyquiz.presentation.ui.component

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.surfdailyquiz.domain.models.CategoryQuiz
import com.example.surfdailyquiz.domain.models.ComplexityQuiz
import com.example.surfdailyquiz.presentation.ui.component.button.ButtonClick
import com.example.surfdailyquiz.presentation.ui.component.button.ExposedDropdownMenuBoxQuestion
import com.example.surfdailyquiz.presentation.ui.theme.SurfDailyQuizTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PreparationQuiz(
    onClickStartQuiz: () -> Unit,
    categories: List<CategoryQuiz>,
    complexity: List<ComplexityQuiz>,
    categoryExpanded: Boolean,
    complexityExpanded: Boolean,
    categorySelected: String?,
    complexitySelected: String?,
    onCategoryExpandedChange: (Boolean) -> Unit,
    onComplexityExpandedChange: (Boolean) -> Unit,
    onCategorySelected: (CategoryQuiz) -> Unit,
    onComplexitySelected: (ComplexityQuiz) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(40.dp),
        modifier = modifier
            .fillMaxWidth()
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .padding(24.dp)
        ) {
            Text(
                text = "Почти готовы!",
                style = SurfDailyQuizTheme.typography.interBold.copy(
                    fontSize = 24.sp,
                )
            )

            Spacer(modifier = Modifier.padding(top = 16.dp))

            Text(
                text = "Осталось выбрать категорию  \nи сложность викторины",
                style = SurfDailyQuizTheme.typography.interRegular.copy(
                    fontSize = 16.sp,
                    lineHeight = 16.sp,
                    color = SurfDailyQuizTheme.colors.black
                ),
                modifier = Modifier.padding(bottom = 40.dp)
            )

            ExposedDropdownMenuBoxQuestion(
                title = "Категория",
                modifier = Modifier.padding(bottom = 20.dp),
                expandedChanged = categoryExpanded,
                listCharacter = categories,
                selectedText = categorySelected,
                onExpandedChange = onCategoryExpandedChange,
                onSelectedTextChange = onCategorySelected,
                labelMapper = { it.name }
            )

            ExposedDropdownMenuBoxQuestion(
                title = "Сложность",
                modifier = Modifier,
                expandedChanged = complexityExpanded,
                listCharacter = complexity,
                selectedText = complexitySelected,
                onExpandedChange = onComplexityExpandedChange,
                onSelectedTextChange = onComplexitySelected,
                labelMapper = { it.displayName }
            )

            ButtonClick(
                text = "Далее",
                modifier = Modifier.padding(top = 40.dp),
                enabled = if (categorySelected != null && complexitySelected != null) true else false,
                onClick = onClickStartQuiz,
            )

            Log.d("MyNewLog", "categorySelected: $categorySelected, complexitySelected: $complexitySelected")
        }
    }
}

@Preview
@Composable
private fun PreparationQuizPreview() {
    SurfDailyQuizTheme {
        val categories = listOf<CategoryQuiz>(
            CategoryQuiz(5, "General Knowledge"),
            CategoryQuiz(5, "Entertainment: Books"),
            CategoryQuiz(5, "Entertainment: Film"),
            CategoryQuiz(5, "Entertainment: Music")
        )

        val complexity = listOf<ComplexityQuiz>(
            ComplexityQuiz("Низкая", "Easy"),
            ComplexityQuiz("Средняя", "Medium"),
            ComplexityQuiz("Высокая", "Hard")
        )

        PreparationQuiz(
            categories = categories,
            complexity = complexity,
            categoryExpanded = true,
            categorySelected = "General Knowledge",
            complexityExpanded = false,
            complexitySelected = "",
            onCategoryExpandedChange = {},
            onCategorySelected = {},
            onComplexityExpandedChange = { },
            onComplexitySelected = { },
            onClickStartQuiz = {},
            modifier = Modifier
        )
    }
}