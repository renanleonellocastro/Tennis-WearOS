package io.github.renanleonellocastro.tennis.wear.ui

import android.os.Bundle
import android.view.KeyEvent
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import io.github.renanleonellocastro.tennis.wear.AppGraph
import io.github.renanleonellocastro.tennis.wear.TennisApplication

/** The only activity: it draws the flow and passes the extra buttons of the watch to it. */
class MainActivity : ComponentActivity() {
    private val graph: AppGraph get() = (application as TennisApplication).graph
    private val stemKeys by lazy { StemKeys(graph.flow) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        PermissionRequest.askMissing(this)
        setContent { TennisNavigation(graph, onExit = ::finish) }
    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent): Boolean = stemKeys.onKey(keyCode) || super.onKeyDown(keyCode, event)
}
