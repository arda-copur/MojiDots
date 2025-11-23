package com.example.mojidots.feature.game.domain.model


data class GridPosition(val x: Int, val y: Int)

sealed class GridShape {
    data class Rectangle(val width: Int, val height: Int) : GridShape()
    data class Custom(val cells: Set<GridPosition>) : GridShape()
    data class LShape(val size: Int) : GridShape()
    data class TShape(val size: Int) : GridShape()
    data class Cross(val size: Int) : GridShape()
    data class Diamond(val size: Int) : GridShape()
}
