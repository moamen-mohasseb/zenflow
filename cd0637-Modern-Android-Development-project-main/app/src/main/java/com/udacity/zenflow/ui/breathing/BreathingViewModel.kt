package com.udacity.zenflow.ui.breathing

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BreathingViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(BreathingUiState())
    val uiState: StateFlow<BreathingUiState> = _uiState.asStateFlow()

    private var breathingJob: Job? = null

    fun toggleSession() {
        if (_uiState.value.isSessionActive) {
            stopSession()
        } else {
            startSession()
        }
    }

    private fun startSession() {
        breathingJob?.cancel()
        breathingJob = viewModelScope.launch {
            while (isActive) {
                runPhase(BreathingPhase.INHALE, 4)
                runPhase(BreathingPhase.HOLD, 7)
                runPhase(BreathingPhase.EXHALE, 8)
            }
        }
    }

    private suspend fun runPhase(phase: BreathingPhase, durationSeconds: Int) {
        val totalMillis = durationSeconds * 1000L
        for (remaining in durationSeconds downTo 1) {
            _uiState.value = BreathingUiState(
                phase = phase,
                isSessionActive = true,
                phaseDuration = totalMillis,
                secondsLeft = remaining
            )
            delay(1000L)
        }
    }

    private fun stopSession() {
        breathingJob?.cancel()
        breathingJob = null
        _uiState.value = BreathingUiState(
            phase = BreathingPhase.IDLE,
            isSessionActive = false,
            phaseDuration = 0L,
            secondsLeft = 0
        )
    }

    override fun onCleared() {
        super.onCleared()
        breathingJob?.cancel()
    }
}

data class BreathingUiState(
    val phase: BreathingPhase = BreathingPhase.IDLE,
    val isSessionActive: Boolean = false,
    val phaseDuration: Long = 0L,
    val secondsLeft: Int = 0
)

enum class BreathingPhase(val instruction: String) {
    IDLE("Ready?"),
    INHALE("Inhale"),
    HOLD("Hold"),
    EXHALE("Exhale")
}
