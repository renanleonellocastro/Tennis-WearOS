package io.github.renanleonellocastro.tennis.wear.ui.practice

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import io.github.renanleonellocastro.tennis.core.app.PracticeActions
import io.github.renanleonellocastro.tennis.core.practice.PracticeBlock
import io.github.renanleonellocastro.tennis.wear.R
import io.github.renanleonellocastro.tennis.wear.ui.common.ChipList
import io.github.renanleonellocastro.tennis.wear.ui.common.ChipRow
import io.github.renanleonellocastro.tennis.wear.ui.common.ScreenFrame

/** The end of a practice: each block and the total, then save or discard. Back goes on practicing. */
@Composable
fun PracticeSummaryScreen(practice: PracticeActions) {
    val blocks = practice.blocks()
    val block = stringResource(R.string.practice_block)
    val lines = blocks.mapIndexed { index, it -> "$block ${index + 1}: ${lineOf(it)}" } +
        "${stringResource(R.string.practice_total)}: ${lineOf(totalOf(blocks))}"
    val rows = listOf(ChipRow(R.string.final_save, practice::save, isPrimary = true), ChipRow(R.string.final_discard, practice::askDiscard))
    ScreenFrame(onBack = practice::backToPractice) { ChipList(rows, stringResource(R.string.end_practice_question), lines) }
}

private fun lineOf(block: PracticeBlock): String = "${block.hits}/${block.shots}" + (block.successPercent?.let { " $it%" }.orEmpty())

private fun totalOf(blocks: List<PracticeBlock>) =
    PracticeBlock(blocks.sumOf { it.hits }, blocks.sumOf { it.misses }, blocks.sumOf { it.durationSeconds }, null, null)
