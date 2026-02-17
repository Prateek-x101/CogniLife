package com.example.cognilife.Data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface JournalDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEntry(entry: JournalEntry) : Long

    @Query("SELECT * FROM journal_entries ORDER by timestamp DESC")
    fun getAllEntries(): Flow<List<JournalEntry>>
}