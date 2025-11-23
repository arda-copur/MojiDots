package com.example.mojidots.feature.game.domain.repository

import com.example.mojidots.feature.game.domain.model.*

/**
 * Repository interface for game operations.
 */
interface IGameRepository {
    
    /**
     * Generate a new grid with the given configuration.
     */
    fun generateGrid(
        gridShape: GridShape,
        availableColors: List<DotColor>,
        obstacles: List<GridPosition> = emptyList(),
        lockedDots: List<GridPosition> = emptyList(),
        anchoredDots: List<GridPosition> = emptyList(),
        frozenDots: List<GridPosition> = emptyList(),
        chainedDots: List<List<GridPosition>> = emptyList()
    ): List<Dot>
    
    /**
     * Process a move and return the new grid state.
     */
    fun processMove(
        grid: List<Dot>,
        path: List<Dot>,
        gridShape: GridShape,
        availableColors: List<DotColor>
    ): ProcessMoveResult
    
    /**
     * Validate if a new dot can be connected to the current path.
     */
    fun validateConnection(currentPath: List<Dot>, newDot: Dot): Boolean
    
    /**
     * Check if there are any valid moves available on the grid.
     */
    fun hasValidMoves(grid: List<Dot>): Boolean
    
    /**
     * Shuffle the grid colors while keeping positions and modifiers.
     */
    fun shuffleGrid(grid: List<Dot>, availableColors: List<DotColor>): List<Dot>
    
    /**
     * Detect if the current path forms a loop.
     */
    fun detectLoop(path: List<Dot>): Boolean
}
