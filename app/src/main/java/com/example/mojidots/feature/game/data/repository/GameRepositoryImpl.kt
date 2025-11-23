package com.example.mojidots.feature.game.data.repository

import com.example.mojidots.feature.game.data.util.GameLogic
import com.example.mojidots.feature.game.data.util.GridShapeGenerator
import com.example.mojidots.feature.game.domain.model.*
import com.example.mojidots.feature.game.domain.repository.IGameRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GameRepositoryImpl @Inject constructor() : IGameRepository {
    
    override fun generateGrid(
        gridShape: GridShape,
        availableColors: List<DotColor>,
        obstacles: List<GridPosition>,
        lockedDots: List<GridPosition>,
        anchoredDots: List<GridPosition>,
        frozenDots: List<GridPosition>,
        chainedDots: List<List<GridPosition>>
    ): List<Dot> {
        return GameLogic.generateGrid(
            gridShape,
            availableColors,
            obstacles,
            lockedDots,
            anchoredDots,
            frozenDots,
            chainedDots
        )
    }
    
    override fun processMove(
        grid: List<Dot>,
        path: List<Dot>,
        gridShape: GridShape,
        availableColors: List<DotColor>
    ): ProcessMoveResult {
        val (newGrid, dotsRemoved) = GameLogic.processMove(grid, path, gridShape, availableColors)
        return ProcessMoveResult(
            newGrid = newGrid,
            dotsRemoved = dotsRemoved,
            score = dotsRemoved
        )
    }
    
    override fun validateConnection(currentPath: List<Dot>, newDot: Dot): Boolean {
        return GameLogic.validateConnection(currentPath, newDot)
    }
    
    override fun hasValidMoves(grid: List<Dot>): Boolean {
        return GameLogic.hasValidMoves(grid)
    }
    
    override fun shuffleGrid(grid: List<Dot>, availableColors: List<DotColor>): List<Dot> {
        return GameLogic.shuffleGrid(grid, availableColors)
    }
    
    override fun detectLoop(path: List<Dot>): Boolean {
        return GameLogic.detectLoop(path)
    }
}
