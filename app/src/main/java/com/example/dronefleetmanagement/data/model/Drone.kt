package com.example.dronefleetmanagement.data.model

import java.io.Serializable

data class Drone(
    val droneId: String,
    val droneName: String,
    val battery: Int,
    val status: String, // Flying, Idle, Charging
    val location: String,
    val altitude: String = "150 m",
    val speed: String = "40 km/h",
    val lastUpdated: String = ""
) : Serializable
