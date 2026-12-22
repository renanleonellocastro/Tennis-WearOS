package io.github.renanleonellocastro.tennis.wear.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import io.github.renanleonellocastro.tennis.core.app.Screen
import io.github.renanleonellocastro.tennis.core.app.TennisFlow
import io.github.renanleonellocastro.tennis.wear.R
import io.github.renanleonellocastro.tennis.wear.ui.common.ConfirmScreen
import io.github.renanleonellocastro.tennis.wear.ui.home.AboutScreen
import io.github.renanleonellocastro.tennis.wear.ui.home.HomeScreen
import io.github.renanleonellocastro.tennis.wear.ui.home.SetupScreen
import io.github.renanleonellocastro.tennis.wear.ui.match.FinalScreen
import io.github.renanleonellocastro.tennis.wear.ui.match.FixScoreScreen
import io.github.renanleonellocastro.tennis.wear.ui.match.MatchMenuScreen
import io.github.renanleonellocastro.tennis.wear.ui.match.MatchScreen
import io.github.renanleonellocastro.tennis.wear.ui.match.ReportScreen
import io.github.renanleonellocastro.tennis.wear.ui.match.TagsScreen
import io.github.renanleonellocastro.tennis.wear.ui.practice.PracticeMenuScreen
import io.github.renanleonellocastro.tennis.wear.ui.practice.PracticeScreen
import io.github.renanleonellocastro.tennis.wear.ui.practice.PracticeSummaryScreen
import io.github.renanleonellocastro.tennis.wear.ui.share.CodeScreen
import io.github.renanleonellocastro.tennis.wear.ui.share.ShareScreen
import kotlin.reflect.KClass

/** The composable of each screen of the flow; a new screen is one more entry. */
object ScreenRoutes {
    private val ROUTES: Map<KClass<out Screen>, @Composable (TennisFlow, Screen, () -> Unit) -> Unit> = mapOf(
        Screen.Home::class to { flow, _, onExit -> HomeScreen(flow.home, onExit) },
        Screen.About::class to { flow, _, _ -> AboutScreen(flow.home) },
        Screen.ConfirmDiscardStored::class to { flow, _, _ -> ConfirmDiscardStored(flow) },
        Screen.Setup::class to { flow, _, _ -> SetupScreen(flow.setup) },
        Screen.Match::class to { flow, _, _ -> MatchScreen(checkNotNull(flow.match).play) },
        Screen.MatchMenu::class to { flow, _, _ -> MatchMenuScreen(checkNotNull(flow.match).menu) },
        Screen.FixScore::class to { flow, _, _ -> FixScoreScreen(checkNotNull(flow.match).menu) },
        Screen.ConfirmEnd::class to { flow, _, _ -> ConfirmEnd(flow) },
        Screen.Final::class to { flow, _, _ -> FinalScreen(checkNotNull(flow.match).final) },
        Screen.Tags::class to { flow, _, _ -> TagsScreen(checkNotNull(flow.match).final) },
        Screen.ConfirmDiscard::class to { flow, _, _ -> ConfirmDiscard(flow) },
        Screen.Report::class to { flow, screen, _ -> ReportScreen(checkNotNull(flow.match).final, (screen as Screen.Report).page) },
        Screen.Share::class to { flow, screen, _ -> ShareScreen(flow.share, (screen as Screen.Share).link) },
        Screen.Code::class to { flow, screen, _ -> CodeScreen(flow.share, (screen as Screen.Code).link) },
        Screen.Practice::class to { flow, _, _ -> PracticeScreen(checkNotNull(flow.practice).actions) },
        Screen.PracticeMenu::class to { flow, _, _ -> PracticeMenuScreen(checkNotNull(flow.practice).actions) },
        Screen.PracticeSummary::class to { flow, _, _ -> PracticeSummaryScreen(checkNotNull(flow.practice).actions) },
    )

    @Composable
    fun Draw(flow: TennisFlow, screen: Screen, onExit: () -> Unit) = ROUTES.getValue(screen::class)(flow, screen, onExit)

    @Composable
    private fun ConfirmEnd(flow: TennisFlow) {
        val menu = checkNotNull(flow.match).menu
        ConfirmScreen(stringResource(R.string.end_match_question), menu::confirmEnd, menu::back)
    }

    @Composable
    private fun ConfirmDiscardStored(flow: TennisFlow) =
        ConfirmScreen(stringResource(R.string.discard_question), flow.home::confirmDiscardStoredMatch, flow.home::backHome)

    /** Discarding asks the same question after a match and after a practice. */
    @Composable
    private fun ConfirmDiscard(flow: TennisFlow) {
        val question = stringResource(R.string.discard_question)
        flow.practice?.actions?.let { ConfirmScreen(question, it::confirmDiscard, it::backToSummary) }
            ?: checkNotNull(flow.match).final.let { ConfirmScreen(question, it::confirmDiscard, it::backToFinal) }
    }
}
