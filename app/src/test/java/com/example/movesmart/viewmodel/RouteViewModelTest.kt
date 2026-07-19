package com.example.movesmart.viewmodel

import com.example.movesmart.data.model.JourneySegment
import com.example.movesmart.data.model.Route
import com.example.movesmart.data.model.TransportType
import com.example.movesmart.data.repository.NoRouteFoundException
import com.example.movesmart.data.repository.RouteRepository
import kotlinx.coroutines.Dispatchers
import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.example.movesmart.viewmodel.RouteUiState
import com.example.movesmart.viewmodel.RouteViewModel
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import kotlinx.coroutines.ExperimentalCoroutinesApi
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test

// Task 5 — tests RouteViewModel in isolation: FakeRouteRepository
// stands in for the real one, letting these tests control exactly what
// the ViewModel receives without depending on any other layer

@OptIn(ExperimentalCoroutinesApi::class)
class RouteViewModelTest {

    // Makes LiveData update synchronously in a plain JVM test, rather
    // than requiring a real Android main-thread Looper.
    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    // A fake standing in for RouteRepository, returning a fixed result
    // instead of talking to any real data source.
    private class FakeSuccessRepository(private val routes: List<Route>) : RouteRepository() {
        override suspend fun getRoutes(from: String, to: String): List<Route> = routes
    }

    private class FakeErrorRepository : RouteRepository() {
        override suspend fun getRoutes(from: String, to: String): List<Route> {
            throw NoRouteFoundException(from = "Berlin Hauptbahnhof", to = "Zoologischer Garten")
        }
    }

    @Test
    fun searchRoutesOnSuccessEmitsSuccessState() = runTest {
        val fakeRoutes = listOf(
            Route(
                id = "test-route-1",
                durationMinutes = 10,
                distanceKm = 1.9,
                segments = listOf(
                    JourneySegment(
                        mode = TransportType.TRAIN,
                        description = "Test segment",
                        durationMinutes = 10
                    )
                ),
                co2SavingsGrams = 90
            )
        )
        val viewModel = RouteViewModel(FakeSuccessRepository(fakeRoutes))

        viewModel.searchRoutes("Berlin Hauptbahnhof", "Alexanderplatz")
        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.uiState.value
        assertTrue(state is RouteUiState.Success)
        assertEquals(fakeRoutes, (state as RouteUiState.Success).routes)
    }

    @Test
    fun searchRoutesOnFailureEmitsErrorState() = runTest {
        val viewModel = RouteViewModel(FakeErrorRepository())

        viewModel.searchRoutes("Berlin Hauptbahnhof", "Zoologischer Garten")
        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.uiState.value
        assertTrue(state is RouteUiState.Error)
        assertTrue((state as RouteUiState.Error).message.contains("No route available"))
    }
}