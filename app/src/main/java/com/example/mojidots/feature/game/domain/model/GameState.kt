package com.example.mojidots.feature.game.domain.model

data class GameState(
    val grid: List<Dot> = emptyList(),
    val currentPath: List<Dot> = emptyList(),
    val score: Int = 0,
    val movesLeft: Int = 0,
    val goals: Map<DotColor, Int> = emptyMap(),
    val isGameOver: Boolean = false,
    val isVictory: Boolean = false,
    val comboCount: Int = 0,
    val lastMoveScore: Int = 0,
    val noMovesAvailable: Boolean = false
)

data class ProcessMoveResult(
    val newGrid: List<Dot>,
    val dotsRemoved: Int,
    val score: Int
)
