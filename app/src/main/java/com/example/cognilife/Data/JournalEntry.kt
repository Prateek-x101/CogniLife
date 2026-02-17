package com.example.cognilife.Data

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "journal_entries")
data class JournalEntry(@PrimaryKey(autoGenerate = true)val id:Int = 0,
                        val content:String,
                        val timestamp: Long = System.currentTimeMillis(),
                        val mood: String? = null,
                        val moodScore: Int? = null,
                        val actionItem: String? = null,
                        val habitsDetected: List<String>? = null

)