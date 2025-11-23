package com.example.mojidots.feature.game.presentation.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mojidots.feature.game.domain.model.Dot
import com.example.mojidots.feature.game.domain.model.DotColor
import com.example.mojidots.feature.game.domain.model.DotModifier
import com.example.mojidots.core.ui.theme.GameTheme
import com.example.mojidots.feature.game.presentation.screen.mapDotColor


@Composable
fun DotView(
    dot: Dot,
    size: Dp,
    isSelected: Boolean,
    theme: GameTheme,
    modifier: Modifier = Modifier
) {
    val baseSize = if (isSelected) size * 0.60f else size * 0.55f

    val animatedSize by animateDpAsState(
        targetValue = baseSize,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "dotSize"
    )

    val scale by animateFloatAsState(
        targetValue = if (isSelected) 1.25f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioLowBouncy,
            stiffness = Spring.StiffnessMediumLow
        ),
        label = "dotScale"
    )

    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val glowAlpha by infiniteTransition.animateFloat(
        initialValue = 0.4f,
        targetValue = 0.7f,
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = EaseInOut),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glowAlpha"
    )
    
    val dotColor = mapDotColor(dot.color, theme)
    val borderColor = dotColor.copy(alpha = 0.4f)

    Box(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center
    ) {
        if (isSelected) {
            Box(
                modifier = Modifier
                    .size(animatedSize * 2f)
                    .clip(CircleShape)
                    .blur(16.dp)
                    .background(dotColor.copy(alpha = glowAlpha * 0.6f), CircleShape)
            )

            Box(
                modifier = Modifier
                    .size(animatedSize * 1.4f)
                    .clip(CircleShape)
                    .blur(8.dp)
                    .background(dotColor.copy(alpha = glowAlpha), CircleShape)
            )
        }

        Box(
            modifier = Modifier
                .size(animatedSize)
                .scale(scale)
                .clip(CircleShape)
                .background(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            dotColor.copy(alpha = 1f),
                            dotColor.copy(alpha = 0.9f)
                        )
                    ),
                    shape = CircleShape
                )
                .border(
                    width = 1.5.dp,
                    color = borderColor,
                    shape = CircleShape
                )
                .then(
                    if (dot.freezeLevel > 0) {
                        Modifier.border(2.dp, Color.Cyan.copy(0.7f), CircleShape)
                    } else Modifier
                ),
            contentAlignment = Alignment.Center
        ) {
            when (dot.modifier) {
                DotModifier.LOCKED -> {
                    Icon(
                        imageVector = Icons.Default.Lock,
                        contentDescription = "Locked",
                        tint = Color.White.copy(0.9f),
                        modifier = Modifier.size(animatedSize * 0.5f)
                    )
                }
                DotModifier.ANCHORED -> {
                    Text(
                        text = "⚓",
                        color = Color.White.copy(0.9f),
                        fontSize = (animatedSize.value * 0.4f).sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                DotModifier.FROZEN -> {
                    Text(
                        text = "❄",
                        color = Color.Cyan.copy(0.9f),
                        fontSize = (animatedSize.value * 0.4f).sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                else -> {
                }
            }
        }
    }
}

@Composable
fun DotView(
    color: DotColor,
    size: Dp,
    isSelected: Boolean,
    theme: GameTheme,
    modifier: Modifier = Modifier
) {
    DotView(
        dot = Dot(color = color, x = 0, y = 0),
        size = size,
        isSelected = isSelected,
        theme = theme,
        modifier = modifier
    )
}
