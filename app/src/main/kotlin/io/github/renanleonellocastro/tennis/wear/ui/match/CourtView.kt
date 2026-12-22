package io.github.renanleonellocastro.tennis.wear.ui.match

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import io.github.renanleonellocastro.tennis.core.flow.CourtSpot
import io.github.renanleonellocastro.tennis.core.flow.MiniCourt
import io.github.renanleonellocastro.tennis.wear.ui.common.TennisColors

private val COURT_WIDTH = 18.dp
private val COURT_HEIGHT = 34.dp
private val ROOM = 6.dp
private val MARK_RADIUS = 2.5.dp
private val LINE = 1.dp

/** Lets the tests find the court, which has no text. */
const val COURT_TAG = "court"

/** The court from above, near end at the bottom: the quarter of the server, the net and a dot behind the baseline for each player. */
@Composable
fun CourtView(court: MiniCourt) {
    Canvas(Modifier.size(COURT_WIDTH + ROOM, COURT_HEIGHT + ROOM * 2).testTag(COURT_TAG)) {
        val origin = Offset((size.width - COURT_WIDTH.toPx()) / 2, ROOM.toPx())
        val area = Size(COURT_WIDTH.toPx(), COURT_HEIGHT.toPx())
        drawRect(TennisColors.Ball, quarterOrigin(origin, area, court.serve), area / 2f)
        drawRect(TennisColors.Muted, origin, area, style = Stroke(LINE.toPx()))
        val netY = origin.y + area.height / 2
        drawLine(TennisColors.Text, Offset(origin.x - ROOM.toPx() / 2, netY), Offset(origin.x + area.width + ROOM.toPx() / 2, netY), LINE.toPx())
        drawCircle(TennisColors.Ball, MARK_RADIUS.toPx(), markCenter(origin, area, court.me))
        drawCircle(TennisColors.Text, MARK_RADIUS.toPx(), markCenter(origin, area, court.opponent))
    }
}

private fun quarterOrigin(origin: Offset, area: Size, spot: CourtSpot): Offset =
    Offset(origin.x + if (spot.isRight) area.width / 2 else 0f, origin.y + if (spot.isNear) area.height / 2 else 0f)

/** Behind the baseline of the player's end, in the middle of the player's half. */
private fun DrawScope.markCenter(origin: Offset, area: Size, spot: CourtSpot): Offset {
    val gap = ROOM.toPx() / 2
    val x = origin.x + area.width * if (spot.isRight) THREE_QUARTERS else ONE_QUARTER
    return Offset(x, if (spot.isNear) origin.y + area.height + gap else origin.y - gap)
}

private const val ONE_QUARTER = 0.25f
private const val THREE_QUARTERS = 0.75f
