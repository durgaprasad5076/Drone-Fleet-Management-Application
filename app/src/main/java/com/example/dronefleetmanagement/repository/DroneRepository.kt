package com.example.dronefleetmanagement.repository

import com.example.dronefleetmanagement.data.model.Drone
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import java.text.SimpleDateFormat
import java.util.*

class DroneRepository {

    fun getDrones(): Flow<List<Drone>> = flow {
        val currentTime = SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date())
        val drones = listOf(
            Drone("GA-001", "Survey Drone", 85, "Flying", "Mysore", lastUpdated = currentTime),
            Drone("GA-002", "Spray Drone", 42, "Idle", "Mandya", lastUpdated = currentTime),
            Drone("GA-003", "Mapping Drone", 18, "Charging", "Bangalore", lastUpdated = currentTime),
            Drone("GA-004", "Inspection Drone", 67, "Flying", "Tumkur", lastUpdated = currentTime),
            Drone("GA-005", "Agriculture Drone", 95, "Idle", "Hassan", lastUpdated = currentTime)
        )
        emit(drones)
    }
}
