package com.example.mojidots.core.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "level_progress")
data class LevelProgressEntity(
    @PrimaryKey val levelId: Int,
    val isCompleted: Boolean = false,
    val stars: Int = 0,
    val highScore: Int = 0,
    val lastPlayedTimestamp: Long = 0
)
