package com.example.movesmart.ui

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.button.MaterialButton
import com.google.android.material.materialswitch.MaterialSwitch
import com.google.android.material.textfield.TextInputLayout
import com.example.movesmart.R
import com.example.movesmart.data.local.MoveSmartDatabase
import com.example.movesmart.data.repository.RouteRepository
import com.example.movesmart.data.source.RouteDataSource
import com.example.movesmart.viewmodel.RouteUiState
import com.example.movesmart.viewmodel.RouteViewModel

class MainActivity : AppCompatActivity() {

    private val database by lazy { MoveSmartDatabase.getInstance(applicationContext) }
    private val repository by lazy { RouteRepository(routeDao = database.routeDao()) }

    private val viewModel: RouteViewModel by viewModels {
        object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return RouteViewModel(repository) as T
            }
        }
    }

    private lateinit var offlineModeSwitch: MaterialSwitch
    private lateinit var fromDropdown: AutoCompleteTextView
    private lateinit var toDropdown: AutoCompleteTextView
    private lateinit var toLayout: TextInputLayout
    private lateinit var searchButton: MaterialButton
    private lateinit var loadingSpinner: android.widget.ProgressBar
    private lateinit var errorText: android.widget.TextView
    private lateinit var routesRecyclerView: androidx.recyclerview.widget.RecyclerView

    private val routeAdapter = RouteAdapter()

    private var selectedFrom: String? = null
    private var selectedTo: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            val basePadding = (16 * resources.displayMetrics.density).toInt()
            v.setPadding(
                basePadding + systemBars.left,
                basePadding + systemBars.top,
                basePadding + systemBars.right,
                basePadding + systemBars.bottom
            )
            insets
        }

        bindViews()
        setupOfflineSwitch()
        setupDropdowns()
        setupRecyclerView()
        setupSearchButton()
        observeUiState()
    }

    private fun bindViews() {
        offlineModeSwitch = findViewById(R.id.offlineModeSwitch)
        fromDropdown = findViewById(R.id.fromDropdown)
        toDropdown = findViewById(R.id.toDropdown)
        toLayout = findViewById(R.id.toLayout)
        searchButton = findViewById(R.id.searchButton)
        loadingSpinner = findViewById(R.id.loadingSpinner)
        errorText = findViewById(R.id.errorText)
        routesRecyclerView = findViewById(R.id.routesRecyclerView)
    }

    private fun setupOfflineSwitch() {
        offlineModeSwitch.setOnCheckedChangeListener { _, isChecked ->
            repository.simulateDataSourceUnavailable = isChecked
        }
    }

    private fun setupDropdowns() {
        val allStations = RouteDataSource.Stations.all

        val fromAdapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, allStations)
        fromDropdown.setAdapter(fromAdapter)

        fromDropdown.setOnItemClickListener { _, _, position, _ ->
            selectedFrom = fromAdapter.getItem(position)
            updateToOptions()
            updateSearchButtonState()
        }

        updateToOptions()

        toDropdown.setOnItemClickListener { _, _, _, _ ->
            selectedTo = toDropdown.text.toString()
            updateSearchButtonState()
        }
    }

    private fun updateToOptions() {
        val options = RouteDataSource.Stations.all.filter { it != selectedFrom }
        val toAdapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, options)
        toDropdown.setAdapter(toAdapter)

        if (selectedTo != null && selectedTo !in options) {
            selectedTo = null
            toDropdown.setText("", false)
        }
    }

    private fun updateSearchButtonState() {
        searchButton.isEnabled = selectedFrom != null && selectedTo != null
    }

    private fun setupRecyclerView() {
        routesRecyclerView.layoutManager = LinearLayoutManager(this)
        routesRecyclerView.adapter = routeAdapter
    }

    private fun setupSearchButton() {
        searchButton.setOnClickListener {
            val from = selectedFrom
            val to = selectedTo
            if (from != null && to != null) {
                viewModel.searchRoutes(from, to)
            }
        }
    }

    private fun observeUiState() {
        viewModel.uiState.observe(this) { state ->
            when (state) {
                is RouteUiState.Idle -> {
                    loadingSpinner.visibility = android.view.View.GONE
                    errorText.visibility = android.view.View.GONE
                    routesRecyclerView.visibility = android.view.View.GONE
                }
                is RouteUiState.Loading -> {
                    loadingSpinner.visibility = android.view.View.VISIBLE
                    errorText.visibility = android.view.View.GONE
                    routesRecyclerView.visibility = android.view.View.GONE
                }
                is RouteUiState.Success -> {
                    loadingSpinner.visibility = android.view.View.GONE
                    errorText.visibility = android.view.View.GONE
                    routesRecyclerView.visibility = android.view.View.VISIBLE
                    routeAdapter.submitList(state.routes)
                }
                is RouteUiState.Error -> {
                    loadingSpinner.visibility = android.view.View.GONE
                    routesRecyclerView.visibility = android.view.View.GONE
                    errorText.visibility = android.view.View.VISIBLE
                    errorText.text = state.message
                }
            }
        }
    }
}