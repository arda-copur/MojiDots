package com.example.mojidots.feature.game.presentation.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mojidots.feature.game.domain.model.DotColor
import com.example.mojidots.core.ui.theme.GameTheme
import com.example.mojidots.feature.game.presentation.screen.mapDotColor

@Composable
fun GoalsDisplay(
    goals: Map<DotColor, Int>,
    theme: GameTheme,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        goals.forEach { (color, count) ->
            if (count > 0) {
                GoalItem(
                    color = color,
                    count = count,
                    theme = theme
                )
            }
        }
    }
}

@Composable
private fun GoalItem(
    color: DotColor,
    count: Int,
    theme: GameTheme
) {
    val dotColor = mapDotColor(color, theme)

    val infiniteTransition = rememberInfiniteTransition(label = "goalPulse")
    val scale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.12f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "goalScale"
    )
    
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.scale(scale)
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .background(dotColor.copy(alpha = 0.6f), CircleShape)
                    .blur(12.dp)
            )
            Box(
                modifier = Modifier
                    .size(30.dp)
                    .background(dotColor.copy(alpha = 0.85f), CircleShape)
                    .blur(4.dp)
            )
            Box(
                modifier = Modifier
                    .size(26.dp)
                    .background(dotColor, CircleShape)
            )
        }
        
        Spacer(modifier = Modifier.width(10.dp))

        Box(contentAlignment = Alignment.Center) {
            Text(
                text = "×$count",
                fontSize = 26.sp,
                fontWeight = FontWeight.ExtraBold,
                color = dotColor.copy(alpha = 0.5f),
                modifier = Modifier.blur(6.dp)
            )
            Text(
                text = "×$count",
                fontSize = 26.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White
            )
        }
    }
}
