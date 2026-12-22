package io.github.renanleonellocastro.tennis.phone

import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity

/** Why the app asks for Health Connect permissions, opened from the Health Connect settings. */
class PrivacyActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_privacy)
        findViewById<Button>(R.id.close).setOnClickListener { finish() }
    }
}
