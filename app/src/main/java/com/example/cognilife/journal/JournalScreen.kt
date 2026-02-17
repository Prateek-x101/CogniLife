package com.example.cognilife.journal

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle


@Composable
fun JournalScreen(viewModel: JournalViewModel = hiltViewModel()) {

    val state by viewModel.state.collectAsStateWithLifecycle()

    Scaffold(modifier = Modifier.fillMaxSize())
    { innerPadding ->
        Column(modifier = Modifier
            .padding(innerPadding)
            .padding(16.dp)
            .fillMaxSize()) {
            Text(text = "The Brain Dump",
            style = MaterialTheme.typography.headlineMedium)

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                value = state.currentJournalInput,
                onValueChange = {newText -> viewModel.processIntent(JournalIntent.UpdateJournalInput(newText))},
                label = {Text("How was you day?")},
                minLines = 6
            )


            Button(
                onClick = {viewModel.processIntent(JournalIntent.SubmitJournalEntry)},
                modifier = Modifier.align(Alignment.End),
                enabled = !state.isLoading && state.currentJournalInput.isNotBlank()
            ) {
                if (state.isLoading){
                    CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp )
                } else {
                    Text("Save Entry")
                }
            }

            Spacer (modifier = Modifier.height(24.dp))
            Text("History", style = MaterialTheme.typography.titleLarge)
            Spacer(Modifier.height(8.dp))


            LazyColumn(Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(state.entries) { entry ->

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = getMoodColor(entry.moodScore).copy(alpha = 0.1f)),
                        border = androidx.compose.foundation.BorderStroke(width = 1.dp, color = getMoodColor(entry.moodScore).copy(alpha = 0.5f))
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = entry.content,
                                style = MaterialTheme.typography.bodyLarge)

                            Spacer(modifier = Modifier.height(8.dp))


                            if(entry.aiAnalysis != null) {
                                Text(
                                    text = "AI Insight: ${entry.aiAnalysis}" +"\nSaved on ${java.util.Date(entry.timestamp)}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                            } else {
                                Text(
                                    text = "(AI is analyzing...)",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.outline
                                )
                            }


                        }
                    }
                }
            }

        }
    }

}
@Composable
fun getMoodColor(score: Int?): androidx.compose.ui.graphics.Color {
    return when (score) {
        in 1..3 -> androidx.compose.ui.graphics.Color(0xFFE57373)
        in 4..7 -> androidx.compose.ui.graphics.Color(0xFF64B5F6)
        in 8..10 -> androidx.compose.ui.graphics.Color(0xFF81c784)
        else -> MaterialTheme.colorScheme.surfaceVariant
    }
}
