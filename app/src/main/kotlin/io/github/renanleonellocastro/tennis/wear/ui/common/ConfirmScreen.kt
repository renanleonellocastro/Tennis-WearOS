package io.github.renanleonellocastro.tennis.wear.ui.common

import androidx.compose.runtime.Composable
import io.github.renanleonellocastro.tennis.wear.R

/** A yes or no question; back means no. */
@Composable
fun ConfirmScreen(question: String, onYes: () -> Unit, onNo: () -> Unit) {
    ScreenFrame(onBack = onNo) {
        ChipList(listOf(ChipRow(R.string.value_yes, onYes, isPrimary = true), ChipRow(R.string.value_no, onNo)), title = question)
    }
}
