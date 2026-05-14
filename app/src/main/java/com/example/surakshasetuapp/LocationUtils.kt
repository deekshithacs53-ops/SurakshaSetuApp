package com.example.surakshasetuapp

import android.location.Location

object LocationUtils {

    fun isNearby(
        userLat: Double,
        userLng: Double,
        alertLat: Double,
        alertLng: Double
    ): Boolean {

        val result = FloatArray(1)

        Location.distanceBetween(
            userLat, userLng,
            alertLat, alertLng,
            result
        )

        return result[0] <= 500
    }
}

