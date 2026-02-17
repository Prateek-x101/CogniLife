package com.example.cognilife.Data

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@TypeConverters(Converters::class)
@Database(entities = [JournalEntry::class],
            version = 3,
            exportSchema = false)
abstract class CogniLifeDatabase: RoomDatabase() {


    abstract fun journalDao(): JournalDao
}