package io.github.renanleonellocastro.tennis.wear.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import io.github.renanleonellocastro.tennis.core.app.Screen
import io.github.renanleonellocastro.tennis.core.app.TennisFlow
import io.github.renanleonellocastro.tennis.wear.AppGraph
import io.github.renanleonellocastro.tennis.wear.ui.common.FarewellBanner
import io.github.renanleonellocastro.tennis.wear.ui.common.TennisTheme

/** Draws the screen the flow is on, with the farewell of a closed session over it; every change of the flow draws it again. */
@Composable
fun TennisNavigation(graph: AppGraph, onExit: () -> Unit) {
    graph.version
    val flow: TennisFlow = graph.flow
    val screen: Screen = flow.screen
    TennisTheme {
        Box {
            ScreenRoutes.Draw(flow, screen, onExit)
            FarewellBanner(flow.farewell)
        }
    }
}
