package com.example.mojidots.core.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.mojidots.core.data.local.dao.LevelProgressDao
import com.example.mojidots.core.data.local.entity.LevelProgressEntity

@Database(
    entities = [LevelProgressEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    
    abstract fun levelProgressDao(): LevelProgressDao
    
    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null
        
        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "mojidots_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
