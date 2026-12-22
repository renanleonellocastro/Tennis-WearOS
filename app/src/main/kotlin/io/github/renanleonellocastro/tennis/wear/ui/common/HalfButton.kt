package io.github.renanleonellocastro.tennis.wear.ui.common

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics

/** One half of the screen as a big tap target: the left half for me, the right half for the opponent. */
@Composable
fun RowScope.HalfButton(description: String, onClick: () -> Unit, content: @Composable ColumnScope.() -> Unit) {
    val modifier = Modifier.weight(1f).fillMaxHeight().semantics { contentDescription = description }.clickable(onClick = onClick)
    Column(modifier, verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally, content = content)
}
