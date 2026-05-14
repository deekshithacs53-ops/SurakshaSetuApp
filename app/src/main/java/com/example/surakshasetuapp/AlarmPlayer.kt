package com.example.surakshasetuapp

import android.content.Context
import android.media.MediaPlayer

class AlarmPlayer(
    private val context: Context
) {

    private var mediaPlayer: MediaPlayer? = null

    fun playAlarm() {

        mediaPlayer = MediaPlayer.create(
            context,
            android.provider.Settings.System.DEFAULT_ALARM_ALERT_URI
        )

        mediaPlayer?.start()
    }
}

