package com.example.dronefleetmanagement.ui.drone_list

import android.content.res.ColorStateList
import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.dronefleetmanagement.data.model.Drone
import com.example.dronefleetmanagement.databinding.ItemDroneBinding

class DroneAdapter(private val onItemClick: (Drone) -> Unit) :
    ListAdapter<Drone, DroneAdapter.DroneViewHolder>(DroneDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DroneViewHolder {
        val binding = ItemDroneBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return DroneViewHolder(binding)
    }

    override fun onBindViewHolder(holder: DroneViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class DroneViewHolder(private val binding: ItemDroneBinding) :
        RecyclerView.ViewHolder(binding.root) {

        init {
            binding.root.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onItemClick(getItem(position))
                }
            }
        }

        fun bind(drone: Drone) {
            binding.apply {
                tvDroneId.text = drone.droneId
                tvDroneName.text = drone.droneName
                tvLocation.text = "Location: ${drone.location}"
                tvStatus.text = "Status: ${drone.status}"
                tvBatteryPercent.text = "${drone.battery}%"
                pbBattery.progress = drone.battery

                val (color, status) = when {
                    drone.battery > 50 -> Color.GREEN to "Healthy"
                    drone.battery in 20..50 -> Color.YELLOW to "Warning"
                    else -> Color.RED to "Critical"
                }

                pbBattery.progressTintList = ColorStateList.valueOf(color)
                tvBatteryStatus.text = status
                tvBatteryStatus.setTextColor(color)
            }
        }
    }

    class DroneDiffCallback : DiffUtil.ItemCallback<Drone>() {
        override fun areItemsTheSame(oldItem: Drone, newItem: Drone): Boolean {
            return oldItem.droneId == newItem.droneId
        }

        override fun areContentsTheSame(oldItem: Drone, newItem: Drone): Boolean {
            return oldItem == newItem
        }
    }
}
