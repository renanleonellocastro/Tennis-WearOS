package io.github.renanleonellocastro.tennis.core.flow

import io.github.renanleonellocastro.tennis.core.model.Player

/** The color a text of the score takes: the one of its player, or amber while the match is paused. */
enum class Tone {
    ME,
    OPPONENT,
    PAUSED,
    ;

    companion object {
        fun of(player: Int): Tone = if (player == Player.ME) ME else OPPONENT
    }
}
