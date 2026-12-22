package io.github.renanleonellocastro.tennis.wear.ui.share

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.Text
import io.github.renanleonellocastro.tennis.core.app.ShareActions
import io.github.renanleonellocastro.tennis.wear.R
import io.github.renanleonellocastro.tennis.wear.ui.common.ScreenFrame

private const val CODE_PIXELS = 480

/** The report link as a QR code on white, the largest square that fits the round screen. */
@Composable
fun CodeScreen(share: ShareActions, link: String) {
    val code = remember(link) { QrCode.of(link, CODE_PIXELS) }
    val description = stringResource(R.string.share_show_code)
    ScreenFrame(onBack = { share.backToShare(link) }) {
        Box(Modifier.fillMaxSize().background(Color.White), contentAlignment = Alignment.Center) {
            code?.let { Image(it, description, Modifier.size(136.dp)) }
                ?: Text(stringResource(R.string.share_too_long), Modifier.padding(24.dp), color = Color.Black, textAlign = TextAlign.Center)
        }
    }
}
