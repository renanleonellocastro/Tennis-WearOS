package io.github.renanleonellocastro.tennis.wear.ui.common

import androidx.annotation.StringRes

/** One button of a [ChipList]: its label, what it does and, for a setting, its current value. */
data class ChipRow(
    @StringRes val label: Int,
    val onClick: () -> Unit,
    @StringRes val value: Int? = null,
    val isPrimary: Boolean = false,
)
