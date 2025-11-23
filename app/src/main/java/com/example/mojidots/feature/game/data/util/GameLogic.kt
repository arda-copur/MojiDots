package com.example.mojidots.feature.game.data.util

import com.example.mojidots.feature.game.domain.model.*
import kotlin.math.abs

object GameLogic {


    fun generateGrid(width: Int, height: Int, availableColors: List<DotColor>): List<Dot> {
        return generateGrid(GridShape.Rectangle(width, height), availableColors, emptyList(), emptyList(), emptyList(), emptyList(), emptyList())
    }
    

    fun generateGrid(
        gridShape: GridShape,
        availableColors: List<DotColor>,
        obstacles: List<GridPosition>,
        lockedDots: List<GridPosition>,
        anchoredDots: List<GridPosition>,
        frozenDots: List<GridPosition>,
        chainedDots: List<List<GridPosition>>
    ): List<Dot> {
        val allPositions = GridShapeGenerator.getPositions(gridShape)
        val validPositions = allPositions - obstacles.toSet()
        
        val grid = mutableListOf<Dot>()
        
        validPositions.forEach { pos ->
            val modifier = when {
                lockedDots.contains(pos) -> DotModifier.LOCKED
                anchoredDots.contains(pos) -> DotModifier.ANCHORED
                else -> DotModifier.NORMAL
            }
            
            val freezeLevel = if (frozenDots.contains(pos)) 1 else 0
            
            val chainId = chainedDots.indexOfFirst { chain -> chain.contains(pos) }
                .let { if (it >= 0) "chain_$it" else null }
            
            grid.add(
                Dot(
                    color = availableColors.random(),
                    x = pos.x,
                    y = pos.y,
                    modifier = modifier,
                    chainId = chainId,
                    freezeLevel = freezeLevel
                )
            )
        }
        
        return grid
    }

    fun validateConnection(
        currentPath: List<Dot>,
        newDot: Dot
    ): Boolean {
        if (currentPath.isEmpty()) {
            return newDot.modifier != DotModifier.LOCKED
        }
        
        val lastDot = currentPath.last()
        
        // Allow backtracking to undo
        if (currentPath.size > 1 && newDot.id == currentPath[currentPath.size - 2].id) {
            return true
        }
        
        if (currentPath.contains(newDot)) {
            return true 
        }
        

        if (newDot.modifier == DotModifier.LOCKED) {
            return false
        }

        val isAdjacent = (abs(lastDot.x - newDot.x) + abs(lastDot.y - newDot.y)) == 1

        val isSameColor = lastDot.color == newDot.color || 
                         lastDot.modifier == DotModifier.RAINBOW || 
                         newDot.modifier == DotModifier.RAINBOW

        return isAdjacent && isSameColor
    }

    fun detectLoop(path: List<Dot>): Boolean {
        if (path.size < 4) {
            android.util.Log.d("GameLogic", "detectLoop: Path too small (${path.size}), no loop")
            return false
        }
        
        val uniqueDots = path.distinctBy { it.id }
        val isLoop = uniqueDots.size != path.size
        
        android.util.Log.d("GameLogic", "detectLoop: Path size=${path.size}, Unique=${uniqueDots.size}, IsLoop=$isLoop")
        if (isLoop) {
            android.util.Log.d("GameLogic", "detectLoop: Path IDs: ${path.map { it.id }}")
            android.util.Log.d("GameLogic", "detectLoop: Unique IDs: ${uniqueDots.map { it.id }}")
        }
        
        return isLoop
    }


    fun processMove(
        grid: List<Dot>,
        path: List<Dot>,
        gridShape: GridShape,
        availableColors: List<DotColor>
    ): Pair<List<Dot>, Int> {
        if (path.isEmpty()) return grid to 0

        val isLoop = detectLoop(path)
        android.util.Log.d("GameLogic", "Is loop: $isLoop")
        
        val dotsToRemove = if (isLoop) {
            val loopColor = path.first().color
            grid.filter { it.color == loopColor }.map { it.id }.toSet()
        } else {
            path.map { it.id }.toSet()
        }

        val remainingDots = grid.filterNot { it.id in dotsToRemove }

        val validPositions = GridShapeGenerator.getPositions(gridShape)
        val (width, height) = GridShapeGenerator.getDimensions(gridShape)

        val affectedColumns = grid.filter { it.id in dotsToRemove }.map { it.x }.toSet()

        val newGrid = mutableListOf<Dot>()
        
        for (x in 0 until width) {
            if (x in affectedColumns) {

                val columnDots = remainingDots.filter { it.x == x }
                val anchoredDots = columnDots.filter { it.modifier == DotModifier.ANCHORED }
                val fallingDots = columnDots.filter { it.modifier != DotModifier.ANCHORED }

                val validYPositions = validPositions.filter { it.x == x }.map { it.y }.sorted()

                val anchoredPositions = anchoredDots.map { it.y }.toSet()
                val availablePositions = validYPositions.filterNot { it in anchoredPositions }

                val sortedFalling = fallingDots.sortedBy { it.y }
                val missingCount = availablePositions.size - sortedFalling.size


                newGrid.addAll(anchoredDots)

                sortedFalling.forEachIndexed { index, dot ->
                    val newY = availablePositions[index + missingCount]
                    newGrid.add(dot.copy(y = newY))
                }

                for (i in 0 until missingCount) {
                    val newY = availablePositions[i]
                    newGrid.add(
                        Dot(
                            color = availableColors.random(),
                            x = x,
                            y = newY
                        )
                    )
                }
            } else {

                val columnDots = remainingDots.filter { it.x == x }
                newGrid.addAll(columnDots)
            }
        }
        
        return newGrid to dotsToRemove.size
    }

    fun processMove(
        grid: List<Dot>,
        path: List<Dot>,
        width: Int,
        height: Int,
        availableColors: List<DotColor>
    ): Pair<List<Dot>, Int> {
        return processMove(grid, path, GridShape.Rectangle(width, height), availableColors)
    }
    

    fun hasValidMoves(grid: List<Dot>): Boolean {
        val dotMap = grid.associateBy { it.x to it.y }
        val visited = mutableSetOf<Pair<Int, Int>>()

        for (startDot in grid) {
            if (startDot.modifier == DotModifier.LOCKED) continue
            if ((startDot.x to startDot.y) in visited) continue

            val path = mutableListOf<Dot>()
            if (findPath(startDot, dotMap, path, visited, startDot.color) && path.size >= 3) {
                return true
            }
        }
        
        android.util.Log.d("GameLogic", "No valid moves found!")
        return false
    }

    private fun findPath(
        current: Dot,
        dotMap: Map<Pair<Int, Int>, Dot>,
        path: MutableList<Dot>,
        globalVisited: MutableSet<Pair<Int, Int>>,
        targetColor: DotColor
    ): Boolean {
        path.add(current)
        globalVisited.add(current.x to current.y)

        if (path.size >= 3) {
            return true
        }

        val directions = listOf(
            0 to -1, // up
            0 to 1,  // down
            -1 to 0, // left
            1 to 0   // right
        )
        
        for ((dx, dy) in directions) {
            val nextPos = (current.x + dx) to (current.y + dy)
            val nextDot = dotMap[nextPos]
            
            if (nextDot != null &&
                nextDot.color == targetColor &&
                nextDot.modifier != DotModifier.LOCKED &&
                nextPos !in path.map { it.x to it.y }) {
                
                if (findPath(nextDot, dotMap, path, globalVisited, targetColor)) {
                    return true
                }
            }
        }
        
        return path.size >= 3
    }

    fun shuffleGrid(grid: List<Dot>, availableColors: List<DotColor>): List<Dot> {
        android.util.Log.d("GameLogic", "Shuffling grid...")
        
        return grid.map { dot ->
            dot.copy(color = availableColors.random())
        }
    }
}
