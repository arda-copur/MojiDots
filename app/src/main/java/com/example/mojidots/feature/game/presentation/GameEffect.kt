package com.example.mojidots.feature.game.presentation

import com.example.mojidots.feature.game.domain.model.Dot

sealed class GameEffect {
    data object NavigateBack : GameEffect()
    data class NavigateToLevel(val levelId: Int) : GameEffect()
    data object PlayPopSound : GameEffect()
    data object Vibrate : GameEffect()
    data class DotsPopped(val dots: List<Dot>) : GameEffect()
}
