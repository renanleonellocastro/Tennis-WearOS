package io.github.renanleonellocastro.tennis.core.app

/** The screens of the app. The match screen also shows the steps of a detailed point (see PointStep). */
sealed interface Screen {
    data object Home : Screen

    data object About : Screen

    data object ConfirmDiscardStored : Screen

    data object Setup : Screen

    data object Match : Screen

    data object MatchMenu : Screen

    data object FixScore : Screen

    data object ConfirmEnd : Screen

    data object Final : Screen

    data object Tags : Screen

    data object ConfirmDiscard : Screen

    data class Report(val page: Int) : Screen

    data class Share(val link: String) : Screen

    data class Code(val link: String) : Screen

    data object Practice : Screen

    data object PracticeMenu : Screen

    data object PracticeSummary : Screen
}
