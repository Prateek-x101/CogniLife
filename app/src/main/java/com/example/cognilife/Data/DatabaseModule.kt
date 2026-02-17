package com.example.cognilife.Data

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule{
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): CogniLifeDatabase{
        return Room.databaseBuilder(
            context,
            CogniLifeDatabase::class.java,
            "cognilife_db"
        )
            .fallbackToDestructiveMigration()
            .build()

    }

    @Provides
    fun provideJounalDao(database: CogniLifeDatabase): JournalDao {
        return database.journalDao()
    }
}