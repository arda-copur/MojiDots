package com.example.mojidots.feature.game.presentation.components

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import com.example.mojidots.feature.game.domain.model.Dot
import com.example.mojidots.core.ui.theme.GameTheme
import com.example.mojidots.feature.game.presentation.screen.ExplosionData
import com.example.mojidots.feature.game.presentation.screen.mapDotColor


@Composable
fun GameBoard(
    grid: List<Dot>,
    currentPath: List<Dot>,
    theme: GameTheme,
    width: Int,
    height: Int,
    explosions: SnapshotStateList<ExplosionData>,
    onDragStart: (Dot) -> Unit,
    onDragEnter: (Dot) -> Unit,
    onDragEnd: () -> Unit,
    modifier: Modifier = Modifier
) {
    BoxWithConstraints(
        modifier = modifier
    ) {
        val boardWidth = maxWidth
        val boardHeight = maxHeight
        val dotSize = boardWidth / width
        val density = LocalDensity.current

        Canvas(modifier = Modifier.fillMaxSize()) {
            if (currentPath.size > 1) {
                for (i in 0 until currentPath.size - 1) {
                    val startDot = currentPath[i]
                    val endDot = currentPath[i + 1]
                    
                    val startX = (startDot.x * dotSize.toPx()) + (dotSize.toPx() / 2)
                    val startY = (startDot.y * dotSize.toPx()) + (dotSize.toPx() / 2)
                    val endX = (endDot.x * dotSize.toPx()) + (dotSize.toPx() / 2)
                    val endY = (endDot.y * dotSize.toPx()) + (dotSize.toPx() / 2)

                    val lineColor = mapDotColor(startDot.color, theme)

                    // Outer glow
                    drawLine(
                        color = lineColor.copy(alpha = 0.2f),
                        start = Offset(startX, startY),
                        end = Offset(endX, endY),
                        strokeWidth = 28f,
                        cap = StrokeCap.Round
                    )
                    
                    // Middle glow
                    drawLine(
                        color = lineColor.copy(alpha = 0.5f),
                        start = Offset(startX, startY),
                        end = Offset(endX, endY),
                        strokeWidth = 16f,
                        cap = StrokeCap.Round
                    )
                    
                    // Core line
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

        // Smooth animated dots
        grid.forEach { dot ->
            key(dot.id) {
                val isSelected = currentPath.any { it.id == dot.id }
                
                // Ultra smooth spring animation
                val animatedX by animateDpAsState(
                    targetValue = dotSize * dot.x,
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioMediumBouncy,
                        stiffness = Spring.StiffnessMediumLow
                    ),
                    label = "dotX_${dot.id}"
                )
                val animatedY by animateDpAsState(
                    targetValue = dotSize * dot.y,
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioMediumBouncy,
                        stiffness = Spring.StiffnessMediumLow
                    ),
                    label = "dotY_${dot.id}"
                )

                DotView(
                    color = dot.color,
                    size = dotSize,
                    isSelected = isSelected,
                    theme = theme,
                    modifier = Modifier.offset(x = animatedX, y = animatedY)
                )
            }
        }
        
        // Particle explosions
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

        // Gesture handler
        Box(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(Unit) {
                    detectDragGestures(
                        onDragStart = { offset ->
                            val x = (offset.x / dotSize.toPx()).toInt()
                            val y = (offset.y / dotSize.toPx()).toInt()
                            if (x in 0 until width && y in 0 until height) {
                                val dot = grid.find { it.x == x && it.y == y }
                                if (dot != null) {
                                    onDragStart(dot)
                                }
                            }
                        },
                        onDrag = { change, _ ->
                            val x = (change.position.x / dotSize.toPx()).toInt()
                            val y = (change.position.y / dotSize.toPx()).toInt()
                            if (x in 0 until width && y in 0 until height) {
                                val dot = grid.find { it.x == x && it.y == y }
                                if (dot != null) {
                                    onDragEnter(dot)
                                }
                            }
                        },
                        onDragEnd = {
                            onDragEnd()
                        }
                    )
                }
        )
    }
}
