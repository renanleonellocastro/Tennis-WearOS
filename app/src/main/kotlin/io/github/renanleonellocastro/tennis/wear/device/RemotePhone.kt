package io.github.renanleonellocastro.tennis.wear.device

import android.content.Context
import android.content.Intent
import androidx.core.net.toUri
import androidx.wear.remote.interactions.RemoteActivityHelper
import io.github.renanleonellocastro.tennis.core.app.PhonePort
import java.util.concurrent.Executors

/** Opens the report link in the browser of the paired phone. */
class RemotePhone(context: Context) : PhonePort {
    private val helper = RemoteActivityHelper(context, Executors.newSingleThreadExecutor())

    override fun open(link: String) {
        val intent = Intent(Intent.ACTION_VIEW, link.toUri()).addCategory(Intent.CATEGORY_BROWSABLE)
        helper.startRemoteActivity(intent)
    }
}
