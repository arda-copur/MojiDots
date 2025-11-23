package com.example.mojidots.core.di

import android.content.Context
import com.example.mojidots.core.data.local.AppDatabase
import com.example.mojidots.core.data.local.dao.LevelProgressDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    
    @Provides
    @Singleton
    fun provideAppDatabase(
        @ApplicationContext context: Context
    ): AppDatabase {
        return AppDatabase.getDatabase(context)
    }
    
    @Provides
    @Singleton
    fun provideLevelProgressDao(
        database: AppDatabase
    ): LevelProgressDao {
        return database.levelProgressDao()
    }
}
