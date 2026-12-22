package io.github.renanleonellocastro.tennis.wear.ui

import androidx.compose.runtime.Composable
import io.github.renanleonellocastro.tennis.core.app.Screen
import io.github.renanleonellocastro.tennis.core.app.TennisFlow
import io.github.renanleonellocastro.tennis.wear.AppGraph
import io.github.renanleonellocastro.tennis.wear.ui.common.TennisTheme

/** Draws the screen the flow is on; every change of the flow draws it again. */
@Composable
fun TennisNavigation(graph: AppGraph, onExit: () -> Unit) {
    graph.version
    val flow: TennisFlow = graph.flow
    val screen: Screen = flow.screen
    TennisTheme { ScreenRoutes.Draw(flow, screen, onExit) }
}
