package com.example.surfdailyquiz.navhost

interface SurfDailyQuizNavigationDestinations {
    val route: String
}

object Home : SurfDailyQuizNavigationDestinations {
    override val route: String
        get() = "homeScreen"
}

object Quiz : SurfDailyQuizNavigationDestinations {
    override val route: String
        get() = "quizScreen"
}

object Finish : SurfDailyQuizNavigationDestinations {
    override val route: String
        get() = "finishScreen"

    const val argShowQuestions = "showQuestions"
    const val argQuizId = "quizId"

    val routeWithArgs = "$route/{$argShowQuestions}?$argQuizId={${argQuizId}}"

    fun createRoute(showQuestions: Boolean, quizId: Int? = null): String {
        return if (quizId != null) "$route/$showQuestions?$argQuizId=$quizId"
        else "$route/$showQuestions" // без quizId
    }
}

object History : SurfDailyQuizNavigationDestinations {
    override val route: String
        get() = "historyScreen"
}