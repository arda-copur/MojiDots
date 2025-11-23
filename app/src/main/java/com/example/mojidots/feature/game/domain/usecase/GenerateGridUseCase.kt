package com.example.mojidots.feature.game.domain.usecase

import com.example.mojidots.feature.game.domain.model.*
import com.example.mojidots.feature.game.domain.repository.IGameRepository
import javax.inject.Inject

/**
 * Use case for generating a new game grid.
 */
class GenerateGridUseCase @Inject constructor(
    private val gameRepository: IGameRepository
) {
    operator fun invoke(
        gridShape: GridShape,
        availableColors: List<DotColor>,
        obstacles: List<GridPosition> = emptyList(),
        lockedDots: List<GridPosition> = emptyList(),
        anchoredDots: List<GridPosition> = emptyList(),
        frozenDots: List<GridPosition> = emptyList(),
        chainedDots: List<List<GridPosition>> = emptyList()
    ): List<Dot> {
        return gameRepository.generateGrid(
            gridShape,
            availableColors,
            obstacles,
            lockedDots,
            anchoredDots,
            frozenDots,
            chainedDots
        )
    }
}
