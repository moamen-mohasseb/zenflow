package com.udacity.zenflow.ui.breathing

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class BreathingViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun initialState_isIdle() {
        val viewModel = BreathingViewModel()
        val state = viewModel.uiState.value

        assertEquals(BreathingPhase.IDLE, state.phase)
        assertFalse(state.isSessionActive)
    }

    @Test
    fun toggleSession_startsAndStopsSession() = runTest {
        val viewModel = BreathingViewModel()

        viewModel.toggleSession()
        testDispatcher.scheduler.runCurrent()

        assertTrue(viewModel.uiState.value.isSessionActive)
        assertEquals(BreathingPhase.INHALE, viewModel.uiState.value.phase)

        viewModel.toggleSession()
        testDispatcher.scheduler.runCurrent()

        assertFalse(viewModel.uiState.value.isSessionActive)
        assertEquals(BreathingPhase.IDLE, viewModel.uiState.value.phase)
    }

    @Test
    fun sessionFlow_progressesThroughPhases() = runTest {
        val viewModel = BreathingViewModel()

        viewModel.toggleSession()
        testDispatcher.scheduler.runCurrent()
        assertEquals(BreathingPhase.INHALE, viewModel.uiState.value.phase)

        // Advance 4 seconds -> HOLD
        testDispatcher.scheduler.advanceTimeBy(4000L)
        testDispatcher.scheduler.runCurrent()
        assertEquals(BreathingPhase.HOLD, viewModel.uiState.value.phase)

        // Advance 7 seconds -> EXHALE
        testDispatcher.scheduler.advanceTimeBy(7000L)
        testDispatcher.scheduler.runCurrent()
        assertEquals(BreathingPhase.EXHALE, viewModel.uiState.value.phase)

        // Advance 8 seconds -> loops back to INHALE
        testDispatcher.scheduler.advanceTimeBy(8000L)
        testDispatcher.scheduler.runCurrent()
        assertEquals(BreathingPhase.INHALE, viewModel.uiState.value.phase)

        // Stop session so infinite loop terminates cleanly
        viewModel.toggleSession()
    }
}
