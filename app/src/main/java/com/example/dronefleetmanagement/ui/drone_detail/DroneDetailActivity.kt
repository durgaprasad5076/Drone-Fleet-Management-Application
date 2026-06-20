package com.example.dronefleetmanagement.ui.drone_detail

import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.dronefleetmanagement.data.model.Drone
import com.example.dronefleetmanagement.databinding.ActivityDroneDetailBinding

class DroneDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDroneDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDroneDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val drone = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra("DRONE_DATA", Drone::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getSerializableExtra("DRONE_DATA") as? Drone
        }

        drone?.let {
            displayDroneDetails(it)
        }
    }

    private fun displayDroneDetails(drone: Drone) {
        binding.apply {
            tvDetailId.text = "ID: ${drone.droneId}"
            tvDetailName.text = "Name: ${drone.droneName}"
            tvDetailStatus.text = "Status: ${drone.status}"
            tvDetailLocation.text = "Location: ${drone.location}"
            tvDetailBattery.text = "Battery: ${drone.battery}%"
            tvDetailAltitude.text = "Altitude: ${drone.altitude}"
            tvDetailSpeed.text = "Speed: ${drone.speed}"
            tvDetailLastUpdated.text = "Last Updated: ${drone.lastUpdated}"
        }
    }
}
