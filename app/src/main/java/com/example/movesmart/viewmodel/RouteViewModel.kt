package com.example.movesmart.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movesmart.data.repository.NoRouteFoundException
import com.example.movesmart.data.repository.RouteRepository
import kotlinx.coroutines.launch

// Task 3 — RouteViewModel. Retrieves
// route data from RouteRepository and exposes a UI state representing
// loading, success, and error conditions, using LiveData.
//
// Coroutines/async handling demonstrated here specifically:
//  - viewModelScope.launch starts a coroutine tied to this ViewModel's
//    lifecycle, so it is automatically cancelled if the ViewModel is
//    cleared mid-request (e.g. the screen is destroyed)
//  - repository.getRoutes() is a suspend function called from inside
//    that coroutine, never blocking the calling thread.
//  - The UI state transitions (Loading -> Success/Error) for asynchronous handling:
//    the result isn't available
//    synchronously, so the UI has something to observe and react to
//    while the coroutine is suspended.
//  - try/catch distinguishes the specific NoRouteFoundException (an
//    expected, modeled failure represented through an unconnected station pair) from any
//    other unexpected exception, giving the UI an accurate error message
//    either way without the ViewModel needing to know Repository internals.

class RouteViewModel(
    private val repository: RouteRepository = RouteRepository()
) : ViewModel() {

    private val _uiState = MutableLiveData<RouteUiState>(RouteUiState.Idle)
    val uiState: LiveData<RouteUiState> = _uiState

    fun searchRoutes(from: String, to: String) {
        _uiState.value = RouteUiState.Loading

        viewModelScope.launch {
            try {
                val routes = repository.getRoutes(from, to)
                _uiState.value = RouteUiState.Success(routes)
            } catch (e: NoRouteFoundException) {
                _uiState.value = RouteUiState.Error(e.message ?: "No route available between these stations.")
            } catch (e: Exception) {
                _uiState.value = RouteUiState.Error("Something went wrong. Please try again.")
            }
        }
    }
}