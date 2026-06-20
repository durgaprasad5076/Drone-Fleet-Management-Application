package com.example.dronefleetmanagement.ui.drone_list

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dronefleetmanagement.data.model.Drone
import com.example.dronefleetmanagement.repository.DroneRepository
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

class DroneListViewModel : ViewModel() {
    private val repository = DroneRepository()

    private val _drones = MutableLiveData<List<Drone>>()
    val drones: LiveData<List<Drone>> = _drones

    private val _filteredDrones = MutableLiveData<List<Drone>>()
    val filteredDrones: LiveData<List<Drone>> = _filteredDrones

    private var allDrones: List<Drone> = emptyList()
    private var currentSearchQuery = ""
    private var currentFilter = "All"
    private var currentSort = ""

    init {
        fetchDrones()
    }

    fun fetchDrones() {
        viewModelScope.launch {
            repository.getDrones().collect { droneList ->
                if (validateData(droneList)) {
                    allDrones = droneList
                    applyFilters()
                } else {
                    _error.value = "Invalid Data Received"
                }
            }
        }
    }

    private fun validateData(drones: List<Drone>): Boolean {
        return drones.all { it.battery in 0..100 }
    }

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    fun searchDrones(query: String) {
        currentSearchQuery = query
        applyFilters()
    }

    fun filterDrones(status: String) {
        currentFilter = status
        applyFilters()
    }

    fun sortDrones(sortType: String) {
        currentSort = sortType
        applyFilters()
    }

    private fun applyFilters() {
        var result = allDrones

        // Search
        if (currentSearchQuery.isNotEmpty()) {
            result = result.filter {
                it.droneId.contains(currentSearchQuery, ignoreCase = true) ||
                        it.droneName.contains(currentSearchQuery, ignoreCase = true) ||
                        it.location.contains(currentSearchQuery, ignoreCase = true)
            }
        }

        // Filter
        if (currentFilter != "All") {
            result = result.filter { it.status.equals(currentFilter, ignoreCase = true) }
        }

        // Sort
        when (currentSort) {
            "Battery High To Low" -> result = result.sortedByDescending { it.battery }
            "Battery Low To High" -> result = result.sortedBy { it.battery }
        }

        _filteredDrones.value = result
    }
}
