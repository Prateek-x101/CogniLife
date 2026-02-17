package com.example.cognilife.journal

import com.example.cognilife.Data.JournalEntry

data class JournalState(val currentJournalInput: String = "",
                        val isLoading: Boolean = false,
                        val errorMessage: String? = null,
                        val entries: List<JournalEntry> = emptyList())


sealed class JournalIntent {
    data class UpdateJournalInput(val input: String) : JournalIntent()
    data object SubmitJournalEntry: JournalIntent()
    data object ClearError : JournalIntent()
}

sealed class JournalEffect{

}