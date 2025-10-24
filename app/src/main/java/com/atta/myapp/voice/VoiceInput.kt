package com.atta.myapp.voice

import android.content.Intent
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.atta.myapp.data.model.ExpenseSource
import com.atta.myapp.ui.vm.ExpenseViewModel
import kotlinx.coroutines.launch

@Composable
fun VoiceExpenseInput(viewModel: ExpenseViewModel) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var recognized by remember { mutableStateOf("") }

    fun startRecognition() {
        val speechRecognizer = SpeechRecognizer.createSpeechRecognizer(context)
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
        }
        speechRecognizer.setRecognitionListener(object : RecognitionListener {
            override fun onResults(results: Bundle?) {
                val text = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)?.firstOrNull()
                if (!text.isNullOrBlank()) {
                    recognized = text
                    val parsed = VoiceExpenseParser.parse(text)
                    val amount = parsed.amount ?: return
                    scope.launch {
                        viewModel.addConfirmed(
                            amount = amount,
                            categoryId = null, // mapping by name can be done later
                            accountId = null,
                            date = parsed.dateMillis,
                            description = text,
                            merchant = null,
                            source = ExpenseSource.VOICE
                        )
                    }
                }
                speechRecognizer.destroy()
            }
            override fun onReadyForSpeech(params: Bundle?) {}
            override fun onRmsChanged(rmsdB: Float) {}
            override fun onBufferReceived(buffer: ByteArray?) {}
            override fun onPartialResults(partialResults: Bundle?) {}
            override fun onEvent(eventType: Int, params: Bundle?) {}
            override fun onBeginningOfSpeech() {}
            override fun onEndOfSpeech() {}
            override fun onError(error: Int) { speechRecognizer.destroy() }
        })
        speechRecognizer.startListening(intent)
    }

    Column(Modifier.fillMaxWidth()) {
        Button(onClick = { startRecognition() }) { Text("Speak expense") }
        if (recognized.isNotBlank()) Text("Heard: $recognized")
    }
}
