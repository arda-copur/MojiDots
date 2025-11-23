package com.example.mojidots.feature.level.domain.model

/**
 * Domain model representing level progress.
 */
data class LevelProgress(
    val levelId: Int,
    val isCompleted: Boolean = false,
    val stars: Int = 0,
    val highScore: Int = 0,
    val lastPlayedTimestamp: Long = 0
)
