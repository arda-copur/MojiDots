package com.example.mojidots.feature.game.presentation

import com.example.mojidots.feature.game.domain.model.Dot

sealed class GameEvent {
    data class LoadLevel(val levelId: Int) : GameEvent()
    data class DragStart(val dot: Dot) : GameEvent()
    data class DragEnter(val dot: Dot) : GameEvent()
    data object DragEnd : GameEvent()
    data object RetryLevel : GameEvent()
    data object NextLevel : GameEvent()
    data object ExitGame : GameEvent()
    data object ShuffleGrid : GameEvent()
}
