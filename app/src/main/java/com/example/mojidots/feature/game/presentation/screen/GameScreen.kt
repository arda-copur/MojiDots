package com.example.mojidots.feature.game.presentation.screen

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.mojidots.R
import com.example.mojidots.feature.game.domain.model.Dot
import com.example.mojidots.feature.game.domain.model.DotColor
import com.example.mojidots.core.ui.theme.GameTheme
import com.example.mojidots.feature.game.presentation.GameEffect
import com.example.mojidots.feature.game.presentation.GameEvent
import com.example.mojidots.feature.game.presentation.GameViewModel
import com.example.mojidots.feature.game.data.util.GridShapeGenerator
import com.example.mojidots.feature.game.presentation.components.*
import kotlinx.coroutines.delay


data class ExplosionData(
    val id: Long,
    val x: Float,
    val y: Float,
    val color: Color
)

@Composable
fun GameScreen(
    viewModel: GameViewModel = hiltViewModel(),
    levelId: Int = 1,
    onBack: () -> Unit = {},
    onNextLevel: () -> Unit = {}
) {
    LaunchedEffect(levelId) {
        viewModel.onEvent(GameEvent.LoadLevel(levelId))
    }

    val state by viewModel.uiState.collectAsState()
    val explosions = remember { mutableStateListOf<ExplosionData>() }

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is GameEffect.NavigateBack -> onBack()
                is GameEffect.NavigateToLevel -> onNextLevel()
                is GameEffect.PlayPopSound -> { /* Play Sound */ }
                is GameEffect.Vibrate -> { /* Haptic */ }
                is GameEffect.DotsPopped -> {
                    val currentTheme = state.level?.theme
                    effect.dots.forEach { dot ->
                        explosions.add(
                            ExplosionData(
                                id = System.nanoTime(),
                                x = dot.x.toFloat(),
                                y = dot.y.toFloat(),
                                color = if (currentTheme != null) mapDotColor(dot.color, currentTheme) else Color.White
                            )
                        )
                    }
                }
            }
        }
    }

    LaunchedEffect(explosions.size) {
        if (explosions.isNotEmpty()) {
            delay(1000)
            explosions.clear()
        }
    }

    val level = state.level ?: return

    val bgDrawable = when (level.theme) {
        is GameTheme.Space -> R.drawable.bg_space
        is GameTheme.ModSynth -> R.drawable.bg_mod_synth
        is GameTheme.Desert -> R.drawable.bg_desert
        is GameTheme.Candy -> R.drawable.bg_candy
        is GameTheme.Ocean -> R.drawable.bg_ocean
        is GameTheme.Cyber -> R.drawable.bg_cyber
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        // Background Level Theme Image
        Image(
            painter = painterResource(id = bgDrawable),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.65f))
        )

        // Game Content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            GameHeader(
                level = level.id,
                score = state.score,
                movesLeft = state.movesLeft,
                theme = level.theme,
                characterRes = level.characterRes
            )

            Spacer(modifier = Modifier.height(20.dp))

            BoxWithConstraints(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .aspectRatio(
                        run {
                            val (w, h) = GridShapeGenerator.getDimensions(level.gridShape)
                            w.toFloat() / h.toFloat()
                        }
                    )
            ) {
                val width = maxWidth
                val height = maxHeight
                val (gridWidth, gridHeight) = GridShapeGenerator.getDimensions(level.gridShape)
                val dotSize = width / gridWidth
                val density = LocalDensity.current


                Canvas(modifier = Modifier.fillMaxSize()) {
                    if (state.currentPath.size > 1) {
                        for (i in 0 until state.currentPath.size - 1) {
                            val startDot = state.currentPath[i]
                            val endDot = state.currentPath[i + 1]
                            
                            val startX = (startDot.x * dotSize.toPx()) + (dotSize.toPx() / 2)
                            val startY = (startDot.y * dotSize.toPx()) + (dotSize.toPx() / 2)
                            val endX = (endDot.x * dotSize.toPx()) + (dotSize.toPx() / 2)
                            val endY = (endDot.y * dotSize.toPx()) + (dotSize.toPx() / 2)

                            val lineColor = mapDotColor(startDot.color, level.theme)


                            drawLine(
                                color = lineColor.copy(alpha = 0.15f),
                                start = Offset(startX, startY),
                                end = Offset(endX, endY),
                                strokeWidth = 24f,
                                cap = StrokeCap.Round
                            )
                            

                            drawLine(
                                color = lineColor.copy(alpha = 0.4f),
                                start = Offset(startX, startY),
                                end = Offset(endX, endY),
                                strokeWidth = 14f,
                                cap = StrokeCap.Round
                            )
                            

                            drawLine(
                                color = lineColor.copy(alpha = 0.9f),
                                start = Offset(startX, startY),
                                end = Offset(endX, endY),
                                strokeWidth = 8f,
                                cap = StrokeCap.Round
                            )
                        }
                    }
                }


                state.grid.forEach { dot ->
                    key(dot.id) {
                        val isSelected = state.currentPath.any { it.id == dot.id }
                        
                        val animatedX by animateDpAsState(
                            targetValue = dotSize * dot.x,
                            animationSpec = spring(
                                dampingRatio = Spring.DampingRatioMediumBouncy,
                                stiffness = Spring.StiffnessMediumLow
                            ),
                            label = "dotX"
                        )
                        val animatedY by animateDpAsState(
                            targetValue = dotSize * dot.y,
                            animationSpec = spring(
                                dampingRatio = Spring.DampingRatioMediumBouncy,
                                stiffness = Spring.StiffnessMediumLow
                            ),
                            label = "dotY"
                        )

                        DotView(
                            dot = dot,
                            size = dotSize,
                            isSelected = isSelected,
                            theme = level.theme,
                            modifier = Modifier.offset(x = animatedX, y = animatedY)
                        )
                    }
                }
                
                // Explosions
                explosions.forEach { explosion ->
                    val centerX = (explosion.x * dotSize.value * density.density) + (dotSize.value * density.density / 2)
                    val centerY = (explosion.y * dotSize.value * density.density) + (dotSize.value * density.density / 2)
                    
                    key(explosion.id) {
                        ParticleExplosion(
                            trigger = explosion.id,
                            x = centerX,
                            y = centerY,
                            color = explosion.color
                        )
                    }
                }


                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .pointerInput(Unit) {
                            detectDragGestures(
                                onDragStart = { offset ->
                                    val x = (offset.x / dotSize.toPx()).toInt()
                                    val y = (offset.y / dotSize.toPx()).toInt()
                                    val dot = state.grid.find { it.x == x && it.y == y }
                                    if (dot != null) {
                                        viewModel.onEvent(GameEvent.DragStart(dot))
                                    }
                                },
                                onDrag = { change, _ ->
                                    val x = (change.position.x / dotSize.toPx()).toInt()
                                    val y = (change.position.y / dotSize.toPx()).toInt()
                                    val dot = state.grid.find { it.x == x && it.y == y }
                                    if (dot != null) {
                                        viewModel.onEvent(GameEvent.DragEnter(dot))
                                    }
                                },
                                onDragEnd = {
                                    viewModel.onEvent(GameEvent.DragEnd)
                                }
                            )
                        }
                )
            }

            Spacer(modifier = Modifier.height(20.dp))


            GoalsDisplay(
                goals = state.goals,
                theme = level.theme
            )

            Spacer(modifier = Modifier.height(16.dp))
        }


        if (state.isGameOver || state.isVictory) {
            GameOverlay(
                isVictory = state.isVictory,
                score = state.score,
                onRetry = { viewModel.onEvent(GameEvent.RetryLevel) },
                onNextLevel = { viewModel.onEvent(GameEvent.NextLevel) },
                onMenu = { viewModel.onEvent(GameEvent.ExitGame) }
            )
        }
        

        if (state.noMovesAvailable && !state.isVictory && !state.isGameOver) {
            NoMovesDialog(
                theme = level.theme,
                onShuffle = { viewModel.onEvent(GameEvent.ShuffleGrid) },
                onRestart = { viewModel.onEvent(GameEvent.RetryLevel) }
            )
        }
    }
}

fun mapDotColor(dotColor: DotColor, theme: GameTheme): Color {
    return when (dotColor) {
        DotColor.COLOR_1 -> theme.dotColors[0]
        DotColor.COLOR_2 -> theme.dotColors[1]
        DotColor.COLOR_3 -> theme.dotColors[2]
        DotColor.COLOR_4 -> theme.dotColors[3]
        DotColor.COLOR_5 -> theme.dotColors[4]
        DotColor.COLOR_6 -> theme.dotColors[5]
    }
}
