package com.example.qrhub.utils

import android.content.Context
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.os.VibrationEffect
import android.os.Vibrator
import com.example.qrhub.R

object VibrationBeepUtils {

    fun vibrateAndBeep(context: Context) {
        try {
            // Vibrate (for haptic feedback)
            val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
            val effect = VibrationEffect.createOneShot(200, VibrationEffect.DEFAULT_AMPLITUDE)
            vibrator.vibrate(effect)

            // Play beep sound
            val mediaPlayer = MediaPlayer.create(context, R.raw.beep)
            mediaPlayer.setOnCompletionListener {
                it.release()
            }
            mediaPlayer.start()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
