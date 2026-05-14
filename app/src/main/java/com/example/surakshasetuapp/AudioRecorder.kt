package com.example.surakshasetuapp

import android.content.Context
import android.media.MediaRecorder
import android.os.Build
import android.os.Environment
import android.widget.Toast
import androidx.annotation.RequiresApi
import java.io.File

class AudioRecorder(private val context: Context) {

    private var recorder: MediaRecorder? = null

    @RequiresApi(Build.VERSION_CODES.S)
    fun startRecording() {

        val audioFile = File(
            context.getExternalFilesDir(Environment.DIRECTORY_MUSIC),
            "emergency_audio.mp3"
        )

        recorder = MediaRecorder(context)

        recorder?.apply {

            setAudioSource(MediaRecorder.AudioSource.MIC)

            setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)

            setAudioEncoder(MediaRecorder.AudioEncoder.AAC)

            setOutputFile(audioFile.absolutePath)

            prepare()

            start()
        }

        Toast.makeText(
            context,
            "Recording Started",
            Toast.LENGTH_SHORT
        ).show()

        android.os.Handler().postDelayed({

            stopRecording()

        }, 30000)
    }

    fun stopRecording() {

        recorder?.apply {

            stop()

            release()
        }

        recorder = null
    }
}