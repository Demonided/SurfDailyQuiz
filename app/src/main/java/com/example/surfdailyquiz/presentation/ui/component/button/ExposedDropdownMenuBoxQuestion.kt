package com.example.surfdailyquiz.presentation.ui.component.button

import android.R.style
import android.media.Image
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.surfdailyquiz.R
import com.example.surfdailyquiz.presentation.ui.theme.SurfDailyQuizTheme

@Composable
fun <T> ExposedDropdownMenuBoxQuestion(
    title: String,
    listCharacter: List<T>,
    selectedText: String?,
    onExpandedChange: (Boolean) -> Unit,
    onSelectedTextChange: (T) -> Unit,
    modifier: Modifier = Modifier,
    expandedChanged: Boolean = false,
    labelMapper: (T) -> String,
) {
    Box(modifier = modifier.fillMaxWidth()) {
        Surface(
            color = SurfDailyQuizTheme.colors.whiteLight,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
                .clickable { onExpandedChange(!expandedChanged) }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 16.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = (selectedText ?: title).toString(),
                        style = if (selectedText == null) {
                            SurfDailyQuizTheme.typography.interBold.copy(
                                fontSize = 16.sp,
                                textAlign = TextAlign.Start,
                                color = SurfDailyQuizTheme.colors.blue
                            )
                        } else {
                            SurfDailyQuizTheme.typography.interRegular.copy(
                                fontSize = 16.sp,
                                textAlign = TextAlign.Start,
                                color = SurfDailyQuizTheme.colors.black
                            )
                        },
                        modifier = Modifier.weight(1f)
                    )

                    Image(
                        painter = if (expandedChanged) {
                            painterResource(R.drawable.arrow_top)
                        } else {
                            painterResource(R.drawable.arrow_bot)
                        },
                        contentDescription = null
                    )
                }

                if (expandedChanged) {
                    LazyColumn(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(listCharacter) { character ->
                            Text(
                                text = labelMapper(character),
                                style = SurfDailyQuizTheme.typography.interRegular.copy(
                                    fontSize = 14.sp,
                                    textAlign = TextAlign.Start,
                                    color = SurfDailyQuizTheme.colors.black
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp)
                                    .clickable {
                                        onSelectedTextChange(character)
                                        onExpandedChange(false)
                                    }
                            )
                        }
                    }
                }
            }
        }

        if (selectedText != null) {
            Text(
                text = title,
                style = SurfDailyQuizTheme.typography.interBold.copy(
                    fontSize = 12.sp,
                    textAlign = TextAlign.Start,
                    color = SurfDailyQuizTheme.colors.blue
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 12.dp)

            )
        }
    }
}

@Preview
@Composable
private fun ExposedDropdownMenuBoxQuestionPreview() {
    SurfDailyQuizTheme {
        Surface(
            color = SurfDailyQuizTheme.colors.blueLight,
            modifier = Modifier.fillMaxSize(),
        ) {
            ExposedDropdownMenuBoxQuestion(
                title = "Категория",
                modifier = Modifier,
                expandedChanged = true,
                listCharacter = listOf("Easy", "Medium", "Hard"),
                selectedText = null,
                onExpandedChange = { },
                onSelectedTextChange = { },
                labelMapper = { it }
            )
        }
    }
}