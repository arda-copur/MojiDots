package com.example.mojidots.feature.game.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mojidots.feature.game.domain.model.Dot
import com.example.mojidots.feature.game.domain.model.DotColor
import com.example.mojidots.feature.level.domain.model.Level


import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class GameState(
    val level: Level? = null,
    val grid: List<Dot> = emptyList(),
    val currentPath: List<Dot> = emptyList(),
    val score: Int = 0,
    val movesLeft: Int = 0,
    val goals: Map<DotColor, Int> = emptyMap(),
    val isGameOver: Boolean = false,
    val isVictory: Boolean = false,
    val comboCount: Int = 0, // Current combo streak
    val lastMoveScore: Int = 0,
    val noMovesAvailable: Boolean = false // No valid moves left
)

@HiltViewModel
class GameViewModel @Inject constructor(
    private val generateGridUseCase: com.example.mojidots.feature.game.domain.usecase.GenerateGridUseCase,
    private val validateConnectionUseCase: com.example.mojidots.feature.game.domain.usecase.ValidateConnectionUseCase,
    private val processMoveUseCase: com.example.mojidots.feature.game.domain.usecase.ProcessMoveUseCase,
    private val checkValidMovesUseCase: com.example.mojidots.feature.game.domain.usecase.CheckValidMovesUseCase,
    private val shuffleGridUseCase: com.example.mojidots.feature.game.domain.usecase.ShuffleGridUseCase,
    private val levelRepository: com.example.mojidots.feature.level.domain.repository.ILevelRepository,
    private val levelProgressRepository: com.example.mojidots.feature.level.domain.repository.ILevelProgressRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(GameState())
    val uiState: StateFlow<GameState> = _uiState.asStateFlow()

    private val _effect = Channel<GameEffect>()
    val effect = _effect.receiveAsFlow()

    fun onEvent(event: GameEvent) {
        when (event) {
            is GameEvent.LoadLevel -> loadLevel(event.levelId)
            is GameEvent.DragStart -> onDotDragStart(event.dot)
            is GameEvent.DragEnter -> onDotDragEnter(event.dot)
            is GameEvent.DragEnd -> onDragEnd()
            is GameEvent.RetryLevel -> {
                _uiState.value.level?.let { loadLevel(it.id) }
            }
            is GameEvent.NextLevel -> {
                val currentId = _uiState.value.level?.id ?: 1
                sendEffect(GameEffect.NavigateToLevel(currentId + 1))
            }
            is GameEvent.ExitGame -> sendEffect(GameEffect.NavigateBack)
            is GameEvent.ShuffleGrid -> shuffleGrid()
        }
    }

    private fun sendEffect(effect: GameEffect) {
        viewModelScope.launch {
            _effect.send(effect)
        }
    }

    private fun loadLevel(levelId: Int) {
        viewModelScope.launch {
            val level = levelRepository.getLevelById(levelId)
            
            // Use new grid generation with all special features
            val grid = generateGridUseCase(
                gridShape = level.gridShape,
                availableColors = level.availableColors,
                obstacles = level.obstacles,
                lockedDots = level.lockedDots,
                anchoredDots = level.anchoredDots,
                frozenDots = level.frozenDots,
                chainedDots = level.chainedDots
            )
            
            _uiState.update {
                it.copy(
                    level = level,
                    grid = grid,
                    score = 0,
                    movesLeft = level.moves,
                    goals = level.goals,
                    isGameOver = false,
                    isVictory = false,
                    currentPath = emptyList(),
                    comboCount = 0,
                    lastMoveScore = 0
                )
            }
        }
    }

    private fun onDotDragStart(dot: Dot) {
        if (_uiState.value.isGameOver || _uiState.value.isVictory) return
        _uiState.update { it.copy(currentPath = listOf(dot)) }
    }

    private fun onDotDragEnter(dot: Dot) {
        val currentState = _uiState.value
        if (currentState.isGameOver || currentState.isVictory) return
        
        val path = currentState.currentPath
        if (validateConnectionUseCase(path, dot)) {
            if (path.size > 1 && path[path.size - 2].id == dot.id) {
                // Backtrack - remove last dot
                _uiState.update { it.copy(currentPath = path.dropLast(1)) }
            } else if (!path.any { it.id == dot.id }) {
                _uiState.update { it.copy(currentPath = path + dot) }
                sendEffect(GameEffect.Vibrate) // Feedback
            }
        }
    }

    private fun onDragEnd() {
        val currentState = _uiState.value
        val path = currentState.currentPath
        
        // Rule: Min 3 dots
        if (path.size >= 3 || (path.size >= 2 && com.example.mojidots.feature.game.data.util.GameLogic.detectLoop(path))) {
             if (path.size >= 3) {
                 processMove(path)
             } else {
                 _uiState.update { it.copy(currentPath = emptyList()) }
             }
        } else {
            _uiState.update { it.copy(currentPath = emptyList()) }
        }
    }

    private fun processMove(path: List<Dot>) {
        val currentState = _uiState.value
        val level = currentState.level ?: return
        
        val result = processMoveUseCase(
            grid = currentState.grid,
            path = path,
            gridShape = level.gridShape,
            availableColors = level.availableColors
        )
        
        val newGrid = result.newGrid
        val poppedCount = result.dotsRemoved

        val poppedColor = path.first().color
        val isGoalColor = currentState.goals.containsKey(poppedColor)
        
        val isLoop = com.example.mojidots.feature.game.data.util.GameLogic.detectLoop(path)
        
        // Calculate score ONLY if it's a goal color
        val moveScore = if (isGoalColor) {
            val baseScore = poppedCount * 10
            val multiplier = if (isLoop) 2 else 1
            val comboBonus = if (poppedCount > 5) (poppedCount - 5) * 5 else 0
            (baseScore + comboBonus) * multiplier
        } else {
            0 // No score for non-goal dots
        }
        
        
        // Calculate how many dots actually count towards the goal
        val currentGoalAmount = currentState.goals[poppedColor] ?: 0
        val actualCountTowardsGoal = if (isGoalColor) minOf(poppedCount, currentGoalAmount) else 0
        
        // Update goals ONLY if it's a goal color
        val newGoals = if (isGoalColor) {
            val newGoal = (currentGoalAmount - actualCountTowardsGoal).coerceAtLeast(0)
            currentState.goals.toMutableMap().apply {
                put(poppedColor, newGoal)
            }
        } else {
            currentState.goals // No change to goals
        }


        val newScore = currentState.score + moveScore
        val newMoves = currentState.movesLeft - 1

        android.util.Log.d("GameViewModel", "=== GOAL UPDATE ===")
        android.util.Log.d("GameViewModel", "Popped color: $poppedColor, Count: $poppedCount")
        android.util.Log.d("GameViewModel", "Actual count towards goal: $actualCountTowardsGoal")
        android.util.Log.d("GameViewModel", "Is goal color: $isGoalColor")
        android.util.Log.d("GameViewModel", "Old goals: ${currentState.goals}")
        android.util.Log.d("GameViewModel", "New goals: $newGoals")
        
        // Victory only when ALL goals are EXACTLY 0
        val isVictory = newGoals.values.all { it == 0 }
        android.util.Log.d("GameViewModel", "Is victory: $isVictory (all goals == 0)")
        
        val isGameOver = newMoves <= 0 && !isVictory

        // Identify popped dots for animation
        val poppedDots = currentState.grid.filter { 
            it.id in (if (isLoop) 
                currentState.grid.filter { d -> d.color == path.first().color }.map { d -> d.id } 
            else 
                path.map { d -> d.id }) 
        }
        
        _uiState.update {
            it.copy(
                grid = newGrid,
                currentPath = emptyList(),
                score = newScore,
                movesLeft = newMoves,
                goals = newGoals,
                isVictory = isVictory,
                isGameOver = isGameOver,
                comboCount = if (poppedCount > 4) it.comboCount + 1 else 0,
                lastMoveScore = moveScore,
                noMovesAvailable = false // Reset flag
            )
        }
        
        sendEffect(GameEffect.DotsPopped(poppedDots))
        if (isGoalColor) {
            sendEffect(GameEffect.PlayPopSound)
        }
        
        // Check if there are any valid moves left
        if (!isVictory && !isGameOver) {
            val hasValidMoves = checkValidMovesUseCase(newGrid)
            if (!hasValidMoves) {
                android.util.Log.d("GameViewModel", "No valid moves available!")
                _uiState.update { it.copy(noMovesAvailable = true) }
            }
        }
        
        // Save progress on victory
        if (isVictory) {
            viewModelScope.launch {
                currentState.level?.let { level ->
                    val stars = when {
                        newScore >= level.goals.values.sum() * 3 -> 3
                        newScore >= level.goals.values.sum() * 2 -> 2
                        else -> 1
                    }
                    levelProgressRepository.saveProgress(
                        levelId = level.id,
                        isCompleted = true,
                        stars = stars,
                        score = newScore
                    )
                    android.util.Log.d("GameViewModel", "Progress saved: Level ${level.id}, Stars: $stars, Score: $newScore")
                }
            }
        }
    }
    
    private fun shuffleGrid() {
        val currentState = _uiState.value
        val level = currentState.level ?: return
        
        android.util.Log.d("GameViewModel", "Shuffling grid...")
        
        val shuffledGrid = shuffleGridUseCase(currentState.grid, level.availableColors)
        
        _uiState.update {
            it.copy(
                grid = shuffledGrid,
                noMovesAvailable = false
            )
        }
        
        sendEffect(GameEffect.Vibrate)
    }
}
