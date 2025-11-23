package com.example.mojidots.feature.level.domain.repository

import com.example.mojidots.feature.level.domain.model.LevelProgress

/**
 * Repository interface for level progress operations.
 */
interface ILevelProgressRepository {
    
    /**
     * Get progress for a specific level.
     */
    suspend fun getLevelProgress(levelId: Int): LevelProgress?
    
    /**
     * Get the last completed level ID.
     */
    suspend fun getLastCompletedLevel(): Int
    
    /**
     * Get the current level (last completed + 1).
     */
    suspend fun getCurrentLevel(): Int
    
    /**
     * Save progress for a level.
     */
    suspend fun saveProgress(
        levelId: Int,
        isCompleted: Boolean,
        stars: Int = 0,
        score: Int = 0
    )
    
    /**
     * Clear all progress.
     */
    suspend fun clearAllProgress()
}
