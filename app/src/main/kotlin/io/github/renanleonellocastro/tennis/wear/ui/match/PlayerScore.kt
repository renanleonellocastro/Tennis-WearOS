package io.github.renanleonellocastro.tennis.wear.ui.match

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.Text
import io.github.renanleonellocastro.tennis.wear.ui.common.TennisColors

private const val SERVE_MARK = "●"

/** The points of one player in big digits, with a dot over the server. */
@Composable
fun PlayerScore(label: String, points: String, isServing: Boolean, color: Color) {
    Text(if (isServing) SERVE_MARK else " ", color = TennisColors.Ball, fontSize = 12.sp)
    Text(points, color = color, fontSize = 44.sp)
    Text(label, color = TennisColors.Muted, fontSize = 12.sp)
}
