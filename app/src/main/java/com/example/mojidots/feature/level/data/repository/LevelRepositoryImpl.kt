package com.example.mojidots.feature.level.data.repository

import com.example.mojidots.R
import com.example.mojidots.core.ui.theme.GameTheme
import com.example.mojidots.feature.game.domain.model.DotColor
import com.example.mojidots.feature.game.domain.model.GridPosition
import com.example.mojidots.feature.game.domain.model.GridShape
import com.example.mojidots.feature.level.domain.model.Level
import com.example.mojidots.feature.level.domain.repository.ILevelRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LevelRepositoryImpl @Inject constructor() : ILevelRepository {

    // Character resources for each theme
    private val characterMap = mapOf(
        GameTheme.Space to R.drawable.char_astronaut,
        GameTheme.ModSynth to R.drawable.char_robot,
        GameTheme.Desert to R.drawable.char_cactus,
        GameTheme.Candy to R.drawable.char_cupcake,
        GameTheme.Ocean to R.drawable.char_fish,
        GameTheme.Cyber to R.drawable.char_hacker
    )

    
    // PLAYABLE progressive level generation
    override suspend fun getLevelById(id: Int): Level {
        val theme = when ((id - 1) % 6) {
            0 -> GameTheme.Space
            1 -> GameTheme.ModSynth
            2 -> GameTheme.Desert
            3 -> GameTheme.Candy
            4 -> GameTheme.Ocean
            else -> GameTheme.Cyber
        }
        
        val character = characterMap[theme]
        
        // Progressive difficulty every 5 levels - ALL PLAYABLE
        return when {
            id <= 5 -> createBasicLevel(id, theme, character)
            id <= 10 -> createLevel6to10(id, theme, character)
            id <= 15 -> createLevel11to15(id, theme, character)
            id <= 20 -> createLevel16to20(id, theme, character)
            id <= 25 -> createLevel21to25(id, theme, character)
            else -> createAdvancedLevel(id, theme, character)
        }
    }
    
    override suspend fun generateLevels(count: Int): List<Level> {
        return (1..count).map { getLevelById(it) }
    }
    
    // Levels 1-5: Basic 6x6 grid - Easy introduction
    private fun createBasicLevel(id: Int, theme: GameTheme, character: Int?): Level {
        val allColors = DotColor.values().toList()
        val colorCount = 3 + (id / 3).coerceAtMost(1) // 3-4 colors
        val availableColors = allColors.shuffled().take(colorCount)
        
        val moves = 30 - (id * 2) // 28, 26, 24, 22, 20
        val goalAmount = 6 + (id * 3) // 9, 12, 15, 18, 21
        
        val primaryColor = availableColors.random()
        val secondaryColor = availableColors.filter { it != primaryColor }.random()
        
        return Level(
            id = id,
            name = "Level $id",
            theme = theme,
            moves = moves,
            goals = mapOf(
                primaryColor to goalAmount / 2,
                secondaryColor to goalAmount / 2
            ),
            availableColors = availableColors,
            gridShape = GridShape.Rectangle(6, 6),
            characterRes = character
        )
    }
    
    // Levels 6-10: Slightly larger grids - Moderate difficulty
    private fun createLevel6to10(id: Int, theme: GameTheme, character: Int?): Level {
        val allColors = DotColor.values().toList()
        val colorCount = 4 // 4 colors
        val availableColors = allColors.shuffled().take(colorCount)
        
        val moves = 25 - (id - 6) // 25, 24, 23, 22, 21
        val goalAmount = 18 + ((id - 5) * 4) // 22, 26, 30, 34, 38
        
        val primaryColor = availableColors.random()
        val secondaryColor = availableColors.filter { it != primaryColor }.random()
        
        // Vary grid size slightly
        val gridShape = when (id) {
            6 -> GridShape.Rectangle(6, 7)
            7 -> GridShape.Rectangle(7, 6)
            8 -> GridShape.Rectangle(7, 7)
            else -> GridShape.Rectangle(6, 7)
        }
        
        return Level(
            id = id,
            name = "Level $id",
            theme = theme,
            moves = moves,
            goals = mapOf(
                primaryColor to goalAmount / 2,
                secondaryColor to goalAmount / 2
            ),
            availableColors = availableColors,
            gridShape = gridShape,
            characterRes = character
        )
    }
    
    // Levels 11-15: Add obstacles - Getting harder
    private fun createLevel11to15(id: Int, theme: GameTheme, character: Int?): Level {
        val allColors = DotColor.values().toList()
        val colorCount = 5 // 5 colors now
        val availableColors = allColors.shuffled().take(colorCount)
        
        val moves = 28 - (id - 11) // 28, 27, 26, 25, 24
        val goalAmount = 30 + ((id - 10) * 5) // 35, 40, 45, 50, 55
        
        val primaryColor = availableColors.random()
        val secondaryColor = availableColors.filter { it != primaryColor }.random()
        val tertiaryColor = availableColors.filter { it != primaryColor && it != secondaryColor }.randomOrNull()
        
        // Add a few obstacles in corners
        val obstacles = when (id) {
            11 -> listOf(GridPosition(0, 0), GridPosition(6, 0))
            12 -> listOf(GridPosition(0, 0), GridPosition(6, 0), GridPosition(0, 6), GridPosition(6, 6))
            13 -> listOf(GridPosition(1, 1), GridPosition(5, 1), GridPosition(1, 5), GridPosition(5, 5))
            else -> listOf(GridPosition(0, 0), GridPosition(6, 6))
        }
        
        val goals = if (tertiaryColor != null) {
            mapOf(
                primaryColor to goalAmount / 3,
                secondaryColor to goalAmount / 3,
                tertiaryColor to goalAmount / 3
            )
        } else {
            mapOf(
                primaryColor to goalAmount / 2,
                secondaryColor to goalAmount / 2
            )
        }
        
        return Level(
            id = id,
            name = "Level $id",
            theme = theme,
            moves = moves,
            goals = goals,
            availableColors = availableColors,
            gridShape = GridShape.Rectangle(7, 7),
            obstacles = obstacles,
            characterRes = character
        )
    }
    
    // Levels 16-20: Add locked dots - Challenging
    private fun createLevel16to20(id: Int, theme: GameTheme, character: Int?): Level {
        val allColors = DotColor.values().toList()
        val colorCount = 5
        val availableColors = allColors.shuffled().take(colorCount)
        
        val moves = 30 - (id - 16) // 30, 29, 28, 27, 26
        val goalAmount = 45 + ((id - 15) * 6) // 51, 57, 63, 69, 75
        
        val primaryColor = availableColors.random()
        val secondaryColor = availableColors.filter { it != primaryColor }.random()
        val tertiaryColor = availableColors.filter { it != primaryColor && it != secondaryColor }.random()
        
        // Add locked dots in strategic positions
        val lockedDots = listOf(
            GridPosition(3, 2),
            GridPosition(3, 4)
        )
        
        return Level(
            id = id,
            name = "Level $id",
            theme = theme,
            moves = moves,
            goals = mapOf(
                primaryColor to goalAmount / 3,
                secondaryColor to goalAmount / 3,
                tertiaryColor to goalAmount / 3
            ),
            availableColors = availableColors,
            gridShape = GridShape.Rectangle(7, 7),
            lockedDots = lockedDots,
            characterRes = character
        )
    }
    
    // Levels 21-25: Add frozen dots - Very challenging
    private fun createLevel21to25(id: Int, theme: GameTheme, character: Int?): Level {
        val allColors = DotColor.values().toList()
        val colorCount = 6 // All 6 colors
        val availableColors = allColors.take(colorCount)
        
        val moves = 35 - (id - 21) // 35, 34, 33, 32, 31
        val goalAmount = 60 + ((id - 20) * 8) // 68, 76, 84, 92, 100
        
        val primaryColor = availableColors.random()
        val secondaryColor = availableColors.filter { it != primaryColor }.random()
        val tertiaryColor = availableColors.filter { it != primaryColor && it != secondaryColor }.random()
        
        // Add frozen dots
        val frozenDots = listOf(
            GridPosition(2, 2),
            GridPosition(4, 2),
            GridPosition(2, 4),
            GridPosition(4, 4)
        )
        
        return Level(
            id = id,
            name = "Level $id",
            theme = theme,
            moves = moves,
            goals = mapOf(
                primaryColor to goalAmount / 3,
                secondaryColor to goalAmount / 3,
                tertiaryColor to goalAmount / 3
            ),
            availableColors = availableColors,
            gridShape = GridShape.Rectangle(7, 7),
            frozenDots = frozenDots,
            characterRes = character
        )
    }
    
    // Levels 26+: Mix of all mechanics - Expert difficulty
    private fun createAdvancedLevel(id: Int, theme: GameTheme, character: Int?): Level {
        val allColors = DotColor.values().toList()
        val colorCount = 6 // All colors
        val availableColors = allColors.take(colorCount)
        
        val moves = 40 - ((id - 26) / 3).coerceAtMost(8) // Gradually decrease
        val goalAmount = 80 + ((id - 25) * 10) // Significantly increase
        
        val primaryColor = availableColors.random()
        val secondaryColor = availableColors.filter { it != primaryColor }.random()
        val tertiaryColor = availableColors.filter { it != primaryColor && it != secondaryColor }.random()
        
        // Rotate grid sizes
        val gridShape = when ((id - 26) % 3) {
            0 -> GridShape.Rectangle(7, 7)
            1 -> GridShape.Rectangle(7, 8)
            else -> GridShape.Rectangle(8, 7)
        }
        
        // Mix of obstacles, locked, and frozen
        val obstacles = listOf(
            GridPosition(0, 0),
            GridPosition(6, 0)
        )
        
        val lockedDots = listOf(
            GridPosition(3, 3)
        )
        
        val frozenDots = listOf(
            GridPosition(2, 2),
            GridPosition(4, 4)
        )
        
        return Level(
            id = id,
            name = "Level $id",
            theme = theme,
            moves = moves,
            goals = mapOf(
                primaryColor to goalAmount / 3,
                secondaryColor to goalAmount / 3,
                tertiaryColor to goalAmount / 3
            ),
            availableColors = availableColors,
            gridShape = gridShape,
            obstacles = obstacles,
            lockedDots = lockedDots,
            frozenDots = frozenDots,
            characterRes = character
        )
    }
}
