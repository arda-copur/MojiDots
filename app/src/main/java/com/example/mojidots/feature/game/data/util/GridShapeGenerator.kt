package com.example.mojidots.feature.game.data.util

import com.example.mojidots.feature.game.domain.model.GridPosition
import com.example.mojidots.feature.game.domain.model.GridShape

object GridShapeGenerator {
    
    fun getPositions(shape: GridShape): Set<GridPosition> {
        return when (shape) {
            is GridShape.Rectangle -> generateRectangle(shape.width, shape.height)
            is GridShape.Custom -> shape.cells
            is GridShape.LShape -> generateLShape(shape.size)
            is GridShape.TShape -> generateTShape(shape.size)
            is GridShape.Cross -> generateCross(shape.size)
            is GridShape.Diamond -> generateDiamond(shape.size)
        }
    }
    
    private fun generateRectangle(width: Int, height: Int): Set<GridPosition> {
        val positions = mutableSetOf<GridPosition>()
        for (y in 0 until height) {
            for (x in 0 until width) {
                positions.add(GridPosition(x, y))
            }
        }
        return positions
    }
    
    private fun generateLShape(size: Int): Set<GridPosition> {
        val positions = mutableSetOf<GridPosition>()
        for (x in 0 until size) {
            positions.add(GridPosition(x, size - 1))
        }
        for (y in 0 until size - 1) {
            positions.add(GridPosition(0, y))
        }
        return positions
    }
    
    private fun generateTShape(size: Int): Set<GridPosition> {
        val positions = mutableSetOf<GridPosition>()
        for (x in 0 until size) {
            positions.add(GridPosition(x, 0))
        }
        val midX = size / 2
        for (y in 1 until size) {
            positions.add(GridPosition(midX, y))
        }
        return positions
    }
    
    private fun generateCross(size: Int): Set<GridPosition> {
        val positions = mutableSetOf<GridPosition>()
        val mid = size / 2

        for (x in 0 until size) {
            positions.add(GridPosition(x, mid))
        }

        for (y in 0 until size) {
            positions.add(GridPosition(mid, y))
        }
        
        return positions
    }
    
    private fun generateDiamond(size: Int): Set<GridPosition> {
        val positions = mutableSetOf<GridPosition>()
        val mid = size / 2
        
        for (y in 0 until size) {
            val distFromMid = kotlin.math.abs(y - mid)
            val width = size - (distFromMid * 2)
            val startX = distFromMid
            
            for (x in 0 until width) {
                positions.add(GridPosition(startX + x, y))
            }
        }
        
        return positions
    }
    
    fun getDimensions(shape: GridShape): Pair<Int, Int> {
        return when (shape) {
            is GridShape.Rectangle -> shape.width to shape.height
            is GridShape.LShape -> shape.size to shape.size
            is GridShape.TShape -> shape.size to shape.size
            is GridShape.Cross -> shape.size to shape.size
            is GridShape.Diamond -> shape.size to shape.size
            is GridShape.Custom -> {
                val maxX = shape.cells.maxOfOrNull { it.x } ?: 0
                val maxY = shape.cells.maxOfOrNull { it.y } ?: 0
                (maxX + 1) to (maxY + 1)
            }
        }
    }
}
