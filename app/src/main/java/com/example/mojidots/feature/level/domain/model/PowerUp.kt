package com.example.mojidots.feature.level.domain.model

/**
 * Enum representing different types of power-ups available in the game.
 */
enum class PowerUpType {
    SHUFFLE,        // Shuffle all dots
    EXTRA_MOVES,    // Add 5 moves
    COLOR_BLAST,    // Remove all dots of selected color
    HAMMER,         // Remove single dot
    ROW_CLEAR,      // Clear entire row
    COLUMN_CLEAR    // Clear entire column
}

/**
 * Domain model representing a power-up.
 */
data class PowerUp(
    val type: PowerUpType,
    val count: Int
)
