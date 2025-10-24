package com.atta.expensetracker.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MicOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.atta.expensetracker.service.VoiceRecognitionService
import kotlinx.coroutines.launch

@Composable
fun VoiceInputButton(
    onVoiceResult: (String) -> Unit
) {
    var isListening by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    // For now, we'll use a simple state-based approach
    // In a real implementation, you'd inject the VoiceRecognitionService

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        FloatingActionButton(
            onClick = {
                if (isListening) {
                    isListening = false
                } else {
                    isListening = true
                    // Simulate voice input for demo purposes
                    scope.launch {
                        kotlinx.coroutines.delay(2000) // Simulate listening time
                        onVoiceResult("I spent 25 pounds on groceries")
                        isListening = false
                    }
                }
            },
            modifier = Modifier.size(80.dp),
            containerColor = if (isListening) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
        ) {
            Icon(
                imageVector = if (isListening) Icons.Default.MicOff else Icons.Default.Mic,
                contentDescription = if (isListening) "Stop listening" else "Start listening",
                modifier = Modifier.size(32.dp)
            )
        }
        
        Text(
            text = if (isListening) "Listening..." else "Tap to speak",
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium,
            color = if (isListening) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface
        )
    }
}