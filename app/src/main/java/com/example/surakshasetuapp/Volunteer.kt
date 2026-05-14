package com.example.surakshasetuapp

data class Volunteer(

    val id: String = "",

    val name: String = "",

    val phone: String = "",

    val location: String = "",

    val latitude: Double = 0.0,

    val longitude: Double = 0.0,

    val verified: Boolean = true,

    val available: Boolean = true,

    val joinedTime: Long = System.currentTimeMillis()
)

