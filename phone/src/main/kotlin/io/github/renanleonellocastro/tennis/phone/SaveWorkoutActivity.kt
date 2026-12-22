package io.github.renanleonellocastro.tennis.phone

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.result.ActivityResultLauncher
import androidx.lifecycle.lifecycleScope
import io.github.renanleonellocastro.tennis.phone.save.SaveFlow
import io.github.renanleonellocastro.tennis.phone.save.SaveScreen
import io.github.renanleonellocastro.tennis.phone.save.SaveStatus
import io.github.renanleonellocastro.tennis.phone.save.WorkoutRecords
import io.github.renanleonellocastro.tennis.phone.save.WorkoutTexts
import kotlinx.coroutines.launch
import java.time.ZoneId

/** Opened by the watch with a workout link; opened from the launcher, it says how to use it. */
class SaveWorkoutActivity : ComponentActivity(), SaveScreen {
    private lateinit var status: TextView
    private lateinit var permissions: ActivityResultLauncher<Set<String>>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_save_workout)
        status = findViewById(R.id.status)
        findViewById<Button>(R.id.close).setOnClickListener { finish() }
        val store = (application as PhoneApplication).healthStore
        val flow = SaveFlow(store, this) { WorkoutRecords(it, WorkoutTexts(resources), ZoneId.systemDefault()) }
        permissions = registerForActivityResult(store.permissionRequest()) { lifecycleScope.launch { flow.onPermissions(it) } }
        lifecycleScope.launch { flow.start(intent?.dataString) }
    }

    override fun show(status: SaveStatus) = this.status.setText(status.text)

    override fun askPermissions(permissions: Set<String>) = this.permissions.launch(permissions)
}
