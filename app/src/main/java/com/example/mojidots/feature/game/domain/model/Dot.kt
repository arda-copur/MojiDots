package com.example.mojidots.feature.game.domain.model

import java.util.UUID

data class Dot(
    val id: String = UUID.randomUUID().toString(),
    val color: DotColor,
    val x: Int, // Grid column
    val y: Int, // Grid row
    val modifier: DotModifier = DotModifier.NORMAL,
    val chainId: String? = null,
    val freezeLevel: Int = 0 // 0 = normal, 1+ = frozen
)
