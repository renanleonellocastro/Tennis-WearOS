package io.github.renanleonellocastro.tennis.wear.ui.common

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.wear.compose.foundation.SwipeToDismissValue
import androidx.wear.compose.foundation.rememberSwipeToDismissBoxState
import androidx.wear.compose.material.SwipeToDismissBox
import kotlinx.coroutines.launch

/**
 * One screen: a swipe to the right, or the back key, runs [onBack]. The box
 * springs back afterwards, because back does not always leave the screen
 * (on the match it undoes the last entry).
 */
@Composable
fun ScreenFrame(onBack: () -> Unit, content: @Composable () -> Unit) {
    val state = rememberSwipeToDismissBoxState()
    val scope = rememberCoroutineScope()
    val onSwiped = {
        onBack()
        scope.launch { state.snapTo(SwipeToDismissValue.Default) }
    }
    BackHandler(onBack = onBack)
    SwipeToDismissBox(onDismissed = { onSwiped() }, state = state) { isBackground -> if (!isBackground) content() }
}
