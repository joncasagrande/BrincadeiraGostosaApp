package com.joncasagrande.brincadeirasgostosas

import android.content.Context
import android.media.AudioManager
import android.media.ToneGenerator
import android.os.Handler
import android.os.Looper
import android.os.VibrationEffect
import android.os.Vibrator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext

private const val TONE_DURATION_MILLIS = 250

@Composable
internal actual fun rememberTimerAlert(): () -> Unit {
    val context = LocalContext.current
    return remember(context) {
        {
            val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
            if (vibrator?.hasVibrator() == true) {
                vibrator.vibrate(VibrationEffect.createOneShot(100, VibrationEffect.DEFAULT_AMPLITUDE))
            }

            val toneGenerator = ToneGenerator(AudioManager.STREAM_NOTIFICATION, 35)
            if (toneGenerator.startTone(ToneGenerator.TONE_PROP_BEEP, TONE_DURATION_MILLIS)) {
                Handler(Looper.getMainLooper()).postDelayed(
                    { toneGenerator.release() },
                    TONE_DURATION_MILLIS.toLong()
                )
            } else {
                toneGenerator.release()
            }
        }
    }
}
