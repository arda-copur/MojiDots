package com.example.mojidots.feature.game.domain.usecase

import com.example.mojidots.feature.game.domain.model.Dot
import com.example.mojidots.feature.game.domain.model.DotColor
import com.example.mojidots.feature.game.domain.repository.IGameRepository
import javax.inject.Inject

/**
 * Use case for shuffling the grid when no moves are available.
 */
class ShuffleGridUseCase @Inject constructor(
    private val gameRepository: IGameRepository
) {
    operator fun invoke(grid: List<Dot>, availableColors: List<DotColor>): List<Dot> {
        return gameRepository.shuffleGrid(grid, availableColors)
    }
}
