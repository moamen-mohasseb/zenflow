package com.udacity.zenflow.ui.breathing

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class BreathingScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun breathingScreen_initialState_displaysReady() {
        val idleState = BreathingUiState(
            phase = BreathingPhase.IDLE,
            isSessionActive = false
        )

        composeTestRule.setContent {
            BreathingScreenContent(
                uiState = idleState,
                onToggleSession = {}
            )
        }

        composeTestRule.onNodeWithText("Ready?").assertIsDisplayed()
    }

    @Test
    fun breathingScreen_activeState_displaysInstructions() {
        val inhaleState = BreathingUiState(
            phase = BreathingPhase.INHALE,
            isSessionActive = true,
            secondsLeft = 4
        )

        composeTestRule.setContent {
            BreathingScreenContent(
                uiState = inhaleState,
                onToggleSession = {}
            )
        }

        composeTestRule.onNodeWithText("Inhale").assertIsDisplayed()
    }

    @Test
    fun breathingScreen_buttonClick_triggersCallback() {
        var clicked = false
        val idleState = BreathingUiState(
            phase = BreathingPhase.IDLE,
            isSessionActive = false
        )

        composeTestRule.setContent {
            BreathingScreenContent(
                uiState = idleState,
                onToggleSession = { clicked = true }
            )
        }

        composeTestRule.onNodeWithText("Start Breathing").performClick()
        assertTrue(clicked)
    }
}
