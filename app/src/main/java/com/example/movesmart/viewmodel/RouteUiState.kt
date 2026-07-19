package com.example.movesmart.viewmodel

import com.example.movesmart.data.model.Route

// Task 3 — represents the UI state RouteViewModel exposes: loading,
// success, and error conditions
sealed interface RouteUiState {
    object Idle : RouteUiState
    object Loading : RouteUiState
    data class Success(val routes: List<Route>) : RouteUiState
    data class Error(val message: String) : RouteUiState
}