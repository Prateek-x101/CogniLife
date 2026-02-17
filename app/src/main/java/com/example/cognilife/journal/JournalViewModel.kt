package com.example.cognilife.journal

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cognilife.Data.JournalRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class JournalViewModel @Inject constructor(private val repository: JournalRepository) : ViewModel() {

    private val _state = MutableStateFlow(JournalState())
    val state: StateFlow<JournalState> = _state

    init {
        observeJournalEntries()
    }

    private fun observeJournalEntries() {
        viewModelScope.launch {
            repository.getJournalEntries().collect { entries ->
                _state.update { it.copy(entries = entries)}
            }
        }
    }


    fun processIntent(intent: JournalIntent) {
        when (intent) {
            is JournalIntent.UpdateJournalInput -> handleUpdateJournalInput(intent)
            is JournalIntent.SubmitJournalEntry -> handleSubmitJournalEntry()
            is JournalIntent.ClearError -> handleClearError()
        }
    }

    private fun handleUpdateJournalInput(intent: JournalIntent.UpdateJournalInput){
        _state.update { currentState ->
            currentState.copy(
                currentJournalInput = intent.input,
                errorMessage = null
            )
        }
    }

    private fun handleSubmitJournalEntry() {
        val content = _state.value.currentJournalInput
        if (content.isBlank()) return

        viewModelScope.launch {
            _state.update { it.copy(currentJournalInput = "") }
            repository.saveAndAnalyzeEntry(content)

        }

    }
    private fun handleClearError(){}


}