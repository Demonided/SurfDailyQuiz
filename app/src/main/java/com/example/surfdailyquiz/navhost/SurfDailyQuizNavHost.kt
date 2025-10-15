package com.example.surfdailyquiz.navhost

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.surfdailyquiz.presentation.ui.screen.FinishQuizScreenContainer
import com.example.surfdailyquiz.presentation.ui.screen.HistoryScreenComponent
import com.example.surfdailyquiz.presentation.ui.screen.HomeScreenContainer
import com.example.surfdailyquiz.presentation.ui.screen.QuizScreenContainer

@Composable
fun SurfDailyQuizNavHost(
    navController: NavHostController,
    startDestination: String,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(route = Home.route) {
            HomeScreenContainer(
                onClickStartQuiz = {
                    navController.navigate(Quiz.route)
                },
                onClickHistory = {
                    navController.navigate(History.route)
                }
            )
        }
        composable(route = Quiz.route) {
            QuizScreenContainer(
                onClick = { quizId ->
                    navController.navigate(Finish.createRoute(false, quizId = quizId.quiz.id))
                },
                onClickBack = {
                    navController.navigate(Home.route) {
                        popUpTo(Quiz.route) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }
        composable(
            route = Finish.routeWithArgs,
            arguments = listOf(
                navArgument(Finish.argShowQuestions) { type = NavType.BoolType },
                navArgument(Finish.argQuizId) {
                    type = NavType.IntType
                    defaultValue = -1
                }
            )
        ) { backStackEntry ->
            val showOfQuestion = backStackEntry.arguments?.getBoolean(Finish.argShowQuestions) == true
            val quizId = backStackEntry.arguments?.getInt(Finish.argQuizId) ?: -1

            if (quizId != -1) {
                FinishQuizScreenContainer(
                    quizId = quizId,
                    showOfQuestion = showOfQuestion,
                    onClick = {
                        navController.navigate(Home.route)
                    }
                )
            }
        }
        composable(route = History.route) {
            HistoryScreenComponent(
                onClick = {
                    navController.navigate(Home.route)
                },
                onClickCurrentQuiz = { quiz ->
                    navController.navigate(Finish.createRoute(true, quizId = quiz.quiz.id))
                }
            )
        }
    }
}