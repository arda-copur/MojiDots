package com.example.mojidots.feature.level.domain.repository

import com.example.mojidots.feature.level.domain.model.Level

/**
 * Repository interface for level operations.
 */
interface ILevelRepository {
    
    /**
     * Get a level by its ID.
     */
    suspend fun getLevelById(levelId: Int): Level
    
    /**
     * Generate levels up to the specified count.
     */
    suspend fun generateLevels(count: Int): List<Level>
}
