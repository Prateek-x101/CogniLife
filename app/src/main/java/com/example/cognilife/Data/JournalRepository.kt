package com.example.cognilife.Data

import com.example.cognilife.Ai.GeminiAiService
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class JournalRepository @Inject constructor(private val journalDao: JournalDao,private val aiService: GeminiAiService) {
    fun getJournalEntries(): Flow<List<JournalEntry>> = journalDao.getAllEntries()

    suspend fun saveAndAnalyzeEntry(content: String){
        val initialEntry = JournalEntry(content = content)
        val newId = journalDao.insertEntry(initialEntry)

        val analysis = aiService.analyzeEntry(content)

        if(analysis != null) {
            val enrichedEntry = initialEntry.copy(id = newId.toInt(),
                                    mood = analysis.mood,
                                    moodScore = analysis.moodScore,
                                    actionItem = analysis.actionItems,
                                    habitsDetected = analysis.habitsDetected)

            journalDao.insertEntry(enrichedEntry)
        }
    }



}