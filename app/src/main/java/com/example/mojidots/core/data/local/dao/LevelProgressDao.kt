package com.example.mojidots.core.data.local.dao

import androidx.room.*
import com.example.mojidots.core.data.local.entity.LevelProgressEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface LevelProgressDao {
    
    @Query("SELECT * FROM level_progress WHERE levelId = :levelId")
    suspend fun getLevelProgress(levelId: Int): LevelProgressEntity?
    
    @Query("SELECT * FROM level_progress ORDER BY levelId ASC")
    fun getAllLevelProgress(): Flow<List<LevelProgressEntity>>
    
    @Query("SELECT MAX(levelId) FROM level_progress WHERE isCompleted = 1")
    suspend fun getLastCompletedLevel(): Int?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdateProgress(progress: LevelProgressEntity)
    
    @Query("DELETE FROM level_progress")
    suspend fun clearAllProgress()
}
