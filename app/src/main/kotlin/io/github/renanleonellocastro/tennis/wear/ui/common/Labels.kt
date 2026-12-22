package io.github.renanleonellocastro.tennis.wear.ui.common

import androidx.annotation.StringRes
import io.github.renanleonellocastro.tennis.core.app.Farewell
import io.github.renanleonellocastro.tennis.core.flow.Notice
import io.github.renanleonellocastro.tennis.core.flow.Pressure
import io.github.renanleonellocastro.tennis.core.model.Ending
import io.github.renanleonellocastro.tennis.core.model.MatchFormat
import io.github.renanleonellocastro.tennis.core.model.MatchKind
import io.github.renanleonellocastro.tennis.core.model.OutSide
import io.github.renanleonellocastro.tennis.core.model.Player
import io.github.renanleonellocastro.tennis.core.model.Surface
import io.github.renanleonellocastro.tennis.core.report.ReportLabel
import io.github.renanleonellocastro.tennis.core.report.ReportTitle
import io.github.renanleonellocastro.tennis.wear.R

/** The text of each value of the core, in the language of the watch. */
object Labels {
    private val FORMATS = mapOf(
        MatchFormat.BEST_OF_3 to R.string.format_best_of_3,
        MatchFormat.BEST_OF_3_MATCH_TIE_BREAK to R.string.format_match_tie_break,
        MatchFormat.ONE_SET to R.string.format_one_set,
        MatchFormat.PRO_SET to R.string.format_pro_set,
        MatchFormat.TIE_BREAK_ONLY to R.string.format_tie_break_only,
    )
    private val ENDINGS = mapOf(
        Ending.WINNER to R.string.ending_winner,
        Ending.ACE to R.string.ending_ace,
        Ending.ERROR_NET to R.string.ending_net,
        Ending.ERROR_OUT to R.string.ending_out,
    )
    private val OUT_SIDES = mapOf(
        OutSide.LONG to R.string.out_long,
        OutSide.WIDE_LEFT to R.string.out_wide_left,
        OutSide.WIDE_RIGHT to R.string.out_wide_right,
        OutSide.OWN_SIDE to R.string.out_own_side,
    )
    private val NOTICES = mapOf(
        Notice.FAULT to R.string.notice_fault,
        Notice.GAME to R.string.notice_game,
        Notice.SET to R.string.notice_set,
        Notice.CHANGE_ENDS to R.string.notice_change_ends,
        Notice.MATCH_OVER to R.string.notice_match_over,
        Notice.UNDO to R.string.notice_undo,
    )
    private val FAREWELLS = mapOf(
        Farewell.SAVED to R.string.message_saved,
        Farewell.DISCARDED to R.string.message_discarded,
    )
    private val PRESSURES = mapOf(
        Pressure.BREAK_POINT to R.string.pressure_break_point,
        Pressure.SET_POINT to R.string.pressure_set_point,
        Pressure.MATCH_POINT to R.string.pressure_match_point,
    )
    private val SURFACES = mapOf(
        Surface.NOT_SET to R.string.tag_not_set,
        Surface.CLAY to R.string.surface_clay,
        Surface.HARD to R.string.surface_hard,
        Surface.GRASS to R.string.surface_grass,
    )
    private val KINDS = mapOf(
        MatchKind.NOT_SET to R.string.tag_not_set,
        MatchKind.MATCH to R.string.kind_match,
        MatchKind.FRIENDLY to R.string.kind_friendly,
    )
    private val REPORT_TITLES = mapOf(
        ReportTitle.SCORE to R.string.report_score,
        ReportTitle.SERVE to R.string.report_serve,
        ReportTitle.POINTS to R.string.report_endings,
        ReportTitle.PRESSURE to R.string.report_pressure,
        ReportTitle.TIME to R.string.report_time,
        ReportTitle.BODY to R.string.report_body,
    )
    private val REPORT_LABELS = mapOf(
        ReportLabel.SET to R.string.report_set,
        ReportLabel.POINTS_WON to R.string.report_points,
        ReportLabel.FIRST_IN to R.string.report_first_in,
        ReportLabel.FIRST_WON to R.string.report_first_won,
        ReportLabel.SECOND_WON to R.string.report_second_won,
        ReportLabel.DOUBLE_FAULTS to R.string.report_double_faults,
        ReportLabel.ACES to R.string.report_aces,
        ReportLabel.WINNERS to R.string.report_winners,
        ReportLabel.NET_ERRORS to R.string.report_net_errors,
        ReportLabel.OUT_ERRORS to R.string.report_out_errors,
        ReportLabel.BREAKS to R.string.report_breaks,
        ReportLabel.SAVED to R.string.report_saved,
        ReportLabel.HOLDS to R.string.report_holds,
        ReportLabel.BEST_RUN to R.string.report_best_run,
        ReportLabel.MATCH_TIME to R.string.report_match_time,
        ReportLabel.AVERAGE_GAME to R.string.report_average_game,
        ReportLabel.LONGEST_GAME to R.string.report_longest_game,
        ReportLabel.PER_POINT to R.string.report_per_point,
        ReportLabel.AVERAGE_HEART_RATE to R.string.report_average_heart_rate,
        ReportLabel.MAX_HEART_RATE to R.string.report_max_heart_rate,
        ReportLabel.KEY_POINTS_HEART_RATE to R.string.report_key_points_heart_rate,
        ReportLabel.CALORIES to R.string.report_calories,
    )

    @StringRes fun format(format: MatchFormat): Int = FORMATS.getValue(format)

    @StringRes fun ending(ending: Int): Int = ENDINGS.getValue(ending)

    @StringRes fun outSide(side: Int): Int = OUT_SIDES.getValue(side)

    /** A point needs no text: its vibration is enough. */
    @StringRes fun notice(notice: Notice): Int? = NOTICES[notice]

    @StringRes fun farewell(farewell: Farewell): Int = FAREWELLS.getValue(farewell)

    @StringRes fun pressure(pressure: Pressure): Int = PRESSURES.getValue(pressure)

    @StringRes fun surface(surface: Surface): Int = SURFACES.getValue(surface)

    @StringRes fun kind(kind: MatchKind): Int = KINDS.getValue(kind)

    @StringRes fun reportTitle(title: ReportTitle): Int = REPORT_TITLES.getValue(title)

    @StringRes fun reportLabel(label: ReportLabel): Int = REPORT_LABELS.getValue(label)

    @StringRes fun yesNo(isYes: Boolean): Int = if (isYes) R.string.value_yes else R.string.value_no

    @StringRes fun player(player: Int): Int = if (player == Player.ME) R.string.player_me else R.string.player_opponent

    @StringRes fun shortPlayer(player: Int): Int = if (player == Player.ME) R.string.label_me else R.string.label_opponent
}
