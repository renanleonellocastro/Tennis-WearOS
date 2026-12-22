package io.github.renanleonellocastro.tennis.wear.ui.share

import android.graphics.Bitmap
import android.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import com.google.zxing.BarcodeFormat
import com.google.zxing.EncodeHintType
import com.google.zxing.WriterException
import com.google.zxing.common.BitMatrix
import com.google.zxing.qrcode.QRCodeWriter
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel

/** Draws a link as a QR code; a link too long for one gives null. */
object QrCode {
    private val HINTS = mapOf(EncodeHintType.ERROR_CORRECTION to ErrorCorrectionLevel.L, EncodeHintType.MARGIN to 2)

    fun of(link: String, size: Int): ImageBitmap? = try {
        bitmapOf(QRCodeWriter().encode(link, BarcodeFormat.QR_CODE, size, size, HINTS)).asImageBitmap()
    } catch (tooLong: WriterException) {
        null
    }

    private fun bitmapOf(matrix: BitMatrix): Bitmap {
        val pixels = IntArray(matrix.width * matrix.height) { index ->
            if (matrix[index % matrix.width, index / matrix.width]) Color.BLACK else Color.WHITE
        }
        return Bitmap.createBitmap(pixels, matrix.width, matrix.height, Bitmap.Config.ARGB_8888)
    }
}
