package com.example.mojidots.feature.level.data.repository

import com.example.mojidots.core.data.local.dao.LevelProgressDao
import com.example.mojidots.core.data.local.entity.LevelProgressEntity
import com.example.mojidots.feature.level.domain.repository.ILevelProgressRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LevelProgressRepositoryImpl @Inject constructor(
    private val levelProgressDao: LevelProgressDao
) : ILevelProgressRepository {
    
    fun getAllLevelProgress(): Flow<List<LevelProgressEntity>> {
        return levelProgressDao.getAllLevelProgress()
    }
    
    override suspend fun getLevelProgress(levelId: Int): com.example.mojidots.feature.level.domain.model.LevelProgress? {
        val entity = levelProgressDao.getLevelProgress(levelId)
        return entity?.let {
            com.example.mojidots.feature.level.domain.model.LevelProgress(
                levelId = it.levelId,
                isCompleted = it.isCompleted,
                stars = it.stars,
                highScore = it.highScore,
                lastPlayedTimestamp = it.lastPlayedTimestamp
            )
        }
    }
    
    override suspend fun getLastCompletedLevel(): Int {
        return levelProgressDao.getLastCompletedLevel() ?: 0
    }
    
    override suspend fun getCurrentLevel(): Int {
        val lastCompleted = getLastCompletedLevel()
        return lastCompleted + 1
    }
    
    override suspend fun saveProgress(
        levelId: Int,
        isCompleted: Boolean,
        stars: Int,
        score: Int
    ) {
        val existing = levelProgressDao.getLevelProgress(levelId)
        val progress = LevelProgressEntity(
            levelId = levelId,
            isCompleted = isCompleted,
            stars = maxOf(stars, existing?.stars ?: 0),
            highScore = maxOf(score, existing?.highScore ?: 0),
            lastPlayedTimestamp = System.currentTimeMillis()
        )
        levelProgressDao.insertOrUpdateProgress(progress)
    }
    
    override suspend fun clearAllProgress() {
        levelProgressDao.clearAllProgress()
    }
}
