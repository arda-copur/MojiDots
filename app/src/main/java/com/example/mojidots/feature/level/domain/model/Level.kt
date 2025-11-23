package com.example.mojidots.feature.level.domain.model

import com.example.mojidots.core.ui.theme.GameTheme
import com.example.mojidots.feature.game.domain.model.DotColor
import com.example.mojidots.feature.game.domain.model.GridPosition
import com.example.mojidots.feature.game.domain.model.GridShape

/**
 * Domain model representing a game level.
 */
data class Level(
    val id: Int,
    val name: String,
    val theme: GameTheme,
    val moves: Int,
    val goals: Map<DotColor, Int>,
    val availableColors: List<DotColor>,
    
    // Grid Configuration
    val gridShape: GridShape = GridShape.Rectangle(6, 6),
    val obstacles: List<GridPosition> = emptyList(),
    
    // Special Dots Configuration
    val lockedDots: List<GridPosition> = emptyList(),
    val anchoredDots: List<GridPosition> = emptyList(),
    val frozenDots: List<GridPosition> = emptyList(),
    val chainedDots: List<List<GridPosition>> = emptyList(),
    
    // Power-ups
    val availablePowerUps: List<PowerUp> = emptyList(),
    
    // Character
    val characterRes: Int? = null
)
