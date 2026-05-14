package com.example.surakshasetuapp

import android.app.Service
import android.content.Intent
import android.os.IBinder

class SOSService : Service() {

    override fun onStartCommand(
        intent: Intent?,
        flags: Int,
        startId: Int
    ): Int {

        SOSManager.sendEmergencyAlert(this)

        return START_STICKY
    }

    override fun onBind(intent: Intent?): IBinder? {
        return null
    }
}