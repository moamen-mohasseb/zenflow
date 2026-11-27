package com.udacity.zenflow.ui.breathing

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.udacity.zenflow.R

@Composable
fun BreathingScreen(
    viewModel: BreathingViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    BreathingScreenContent(
        uiState = uiState,
        onToggleSession = { viewModel.toggleSession() }
    )
}

@Composable
fun BreathingScreenContent(
    uiState: BreathingUiState,
    onToggleSession: () -> Unit
) {
    val targetScale = when (uiState.phase) {
        BreathingPhase.IDLE -> 0.65f
        BreathingPhase.INHALE -> 1.15f
        BreathingPhase.HOLD -> 1.15f
        BreathingPhase.EXHALE -> 0.65f
    }

    val animationDurationMillis = when (uiState.phase) {
        BreathingPhase.INHALE -> 4000
        BreathingPhase.HOLD -> 500
        BreathingPhase.EXHALE -> 8000
        BreathingPhase.IDLE -> 600
    }

    val animatedScale by animateFloatAsState(
        targetValue = targetScale,
        animationSpec = tween(
            durationMillis = animationDurationMillis,
            easing = FastOutSlowInEasing
        ),
        label = "breathing_scale"
    )

    val targetColor = when (uiState.phase) {
        BreathingPhase.IDLE -> MaterialTheme.colorScheme.secondaryContainer
        BreathingPhase.INHALE -> MaterialTheme.colorScheme.primary
        BreathingPhase.HOLD -> MaterialTheme.colorScheme.tertiary
        BreathingPhase.EXHALE -> MaterialTheme.colorScheme.secondary
    }

    val animatedColor by animateColorAsState(
        targetValue = targetColor,
        animationSpec = tween(durationMillis = 800),
        label = "breathing_color"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(top = 16.dp)
        ) {
            Text(
                text = "4-7-8 Guided Breathing",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Inhale 4s • Hold 7s • Exhale 8s",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.size(260.dp)
        ) {
            // Outer halo ring
            Box(
                modifier = Modifier
                    .size(220.dp)
                    .scale(animatedScale * 1.12f)
                    .clip(CircleShape)
                    .background(animatedColor.copy(alpha = 0.2f))
            )

            // Main animated breathing circle
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(200.dp)
                    .scale(animatedScale)
                    .clip(CircleShape)
                    .background(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                animatedColor.copy(alpha = 0.85f),
                                animatedColor
                            )
                        )
                    )
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = uiState.phase.instruction,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                    if (uiState.isSessionActive && uiState.secondsLeft > 0) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "${uiState.secondsLeft}s",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f)
                        )
                    }
                }
            }
        }

        Button(
            onClick = onToggleSession,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
        ) {
            Text(
                text = if (uiState.isSessionActive) {
                    stringResource(R.string.stop_session)
                } else {
                    stringResource(R.string.start_breathing)
                },
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}
