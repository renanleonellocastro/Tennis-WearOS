package io.github.renanleonellocastro.tennis.wear.ui.match

import androidx.compose.runtime.Composable
import io.github.renanleonellocastro.tennis.core.app.MatchMenuActions
import io.github.renanleonellocastro.tennis.core.model.Player
import io.github.renanleonellocastro.tennis.wear.R
import io.github.renanleonellocastro.tennis.wear.ui.common.ChipList
import io.github.renanleonellocastro.tennis.wear.ui.common.ChipRow
import io.github.renanleonellocastro.tennis.wear.ui.common.ScreenFrame

/** Fixes the score by whole games, for a game logged wrong or not logged at all. */
@Composable
fun FixScoreScreen(menu: MatchMenuActions) {
    val rows = listOf(
        ChipRow(R.string.fix_undo_game, menu::undoGame),
        ChipRow(R.string.fix_game_me, { menu.awardGame(Player.ME) }),
        ChipRow(R.string.fix_game_opponent, { menu.awardGame(Player.OPPONENT) }),
    )
    ScreenFrame(onBack = menu::back) { ChipList(rows) }
}
