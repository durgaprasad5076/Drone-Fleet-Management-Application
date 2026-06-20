package com.example.dronefleetmanagement.ui.drone_list

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.dronefleetmanagement.data.model.Drone
import com.example.dronefleetmanagement.databinding.ActivityDroneListBinding
import com.example.dronefleetmanagement.ui.drone_detail.DroneDetailActivity

class DroneListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDroneListBinding
    private val viewModel: DroneListViewModel by viewModels()
    private lateinit var adapter: DroneAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDroneListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupSearchView()
        setupFilters()
        setupSort()
        setupSwipeRefresh()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        adapter = DroneAdapter { drone ->
            val intent = Intent(this, DroneDetailActivity::class.java).apply {
                putExtra("DRONE_DATA", drone)
            }
            startActivity(intent)
        }
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    private fun setupSearchView() {
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                viewModel.searchDrones(query ?: "")
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                viewModel.searchDrones(newText ?: "")
                return true
            }
        })
    }

    private fun setupFilters() {
        binding.chipGroupFilter.setOnCheckedChangeListener { _, checkedId ->
            val status = when (checkedId) {
                binding.chipFlying.id -> "Flying"
                binding.chipIdle.id -> "Idle"
                binding.chipCharging.id -> "Charging"
                else -> "All"
            }
            viewModel.filterDrones(status)
        }
    }

    private fun setupSort() {
        binding.fabSort.setOnClickListener {
            val options = arrayOf("Battery High To Low", "Battery Low To High")
            AlertDialog.Builder(this)
                .setTitle("Sort By")
                .setItems(options) { _, which ->
                    viewModel.sortDrones(options[which])
                }
                .show()
        }
    }

    private fun setupSwipeRefresh() {
        binding.swipeRefresh.setOnRefreshListener {
            viewModel.fetchDrones()
            binding.swipeRefresh.isRefreshing = false
        }
    }

    private fun observeViewModel() {
        viewModel.filteredDrones.observe(this) { drones ->
            if (drones.isEmpty()) {
                binding.tvEmptyState.visibility = View.VISIBLE
                binding.tvEmptyState.text = if (binding.searchView.query.isNotEmpty()) "No Drones Found" else "No Drones Available"
                adapter.submitList(emptyList())
            } else {
                binding.tvEmptyState.visibility = View.GONE
                adapter.submitList(drones)
            }
            updateDashboard(drones)
        }

        viewModel.error.observe(this) { message ->
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
        }
    }

    private fun updateDashboard(drones: List<Drone>) {
        binding.apply {
            tvTotalDrones.text = "Total: ${drones.size}"
            tvFlyingCount.text = "Flying: ${drones.count { it.status == "Flying" }}"
            tvIdleCount.text = "Idle: ${drones.count { it.status == "Idle" }}"
            tvChargingCount.text = "Charging: ${drones.count { it.status == "Charging" }}"
        }
    }
}
