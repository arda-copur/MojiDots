package com.example.mojidots.feature.game.domain.usecase

import com.example.mojidots.feature.game.domain.model.Dot
import com.example.mojidots.feature.game.domain.repository.IGameRepository
import javax.inject.Inject

/**
 * Use case for validating if a dot can be connected to the current path.
 */
class ValidateConnectionUseCase @Inject constructor(
    private val gameRepository: IGameRepository
) {
    operator fun invoke(currentPath: List<Dot>, newDot: Dot): Boolean {
        return gameRepository.validateConnection(currentPath, newDot)
    }
}
