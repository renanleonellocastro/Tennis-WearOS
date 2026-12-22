package io.github.renanleonellocastro.tennis.wear.ui.match

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.Text
import io.github.renanleonellocastro.tennis.core.flow.ServeMark
import io.github.renanleonellocastro.tennis.wear.ui.common.TennisColors

private const val SERVE_MARK = "●"
private const val SECOND_SERVE_MARK = "2"

/** The points of one player in big digits, with the serve ball over the server. */
@Composable
fun PlayerScore(label: String, points: String, mark: ServeMark, color: Color) {
    ServeBall(mark)
    Text(points, color = color, fontSize = 44.sp)
    Text(label, color = TennisColors.Muted, fontSize = 12.sp)
}

/** The ball of the server; it carries a 2 on a second serve. */
@Composable
private fun ServeBall(mark: ServeMark) {
    if (mark != ServeMark.SECOND) {
        Text(if (mark == ServeMark.FIRST) SERVE_MARK else " ", color = TennisColors.Ball, fontSize = 12.sp)
        return
    }
    Box(Modifier.size(15.dp).background(TennisColors.Ball, CircleShape), contentAlignment = Alignment.Center) {
        Text(SECOND_SERVE_MARK, color = TennisColors.Court, fontSize = 10.sp)
    }
}
