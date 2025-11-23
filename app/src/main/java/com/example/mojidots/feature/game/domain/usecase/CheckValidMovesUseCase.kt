package com.example.mojidots.feature.game.domain.usecase

import com.example.mojidots.feature.game.domain.model.Dot
import com.example.mojidots.feature.game.domain.repository.IGameRepository
import javax.inject.Inject

/**
 * Use case for checking if there are any valid moves available on the grid.
 */
class CheckValidMovesUseCase @Inject constructor(
    private val gameRepository: IGameRepository
) {
    operator fun invoke(grid: List<Dot>): Boolean {
        return gameRepository.hasValidMoves(grid)
    }
}
