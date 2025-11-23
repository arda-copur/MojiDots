package com.example.mojidots.feature.game.domain.usecase

import com.example.mojidots.feature.game.domain.model.*
import com.example.mojidots.feature.game.domain.repository.IGameRepository
import javax.inject.Inject

/**
 * Use case for processing a move in the game.
 */
class ProcessMoveUseCase @Inject constructor(
    private val gameRepository: IGameRepository
) {
    operator fun invoke(
        grid: List<Dot>,
        path: List<Dot>,
        gridShape: GridShape,
        availableColors: List<DotColor>
    ): ProcessMoveResult {
        return gameRepository.processMove(grid, path, gridShape, availableColors)
    }
}
