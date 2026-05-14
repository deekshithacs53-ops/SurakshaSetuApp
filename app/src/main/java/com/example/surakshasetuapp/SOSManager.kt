package com.example.surakshasetuapp

import android.content.Context
import android.widget.Toast

object SOSManager {

    fun sendEmergencyAlert(context: Context) {

        Toast.makeText(
            context,
            "Alert Sent To Safe Circle",
            Toast.LENGTH_LONG
        ).show()
    }
}

