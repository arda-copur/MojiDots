package com.example.mojidots.feature.game.presentation.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mojidots.core.ui.theme.GameTheme

@Composable
fun GameHeader(
    level: Int,
    score: Int,
    movesLeft: Int,
    theme: GameTheme,
    characterRes: Int? = null,
    modifier: Modifier = Modifier
) {
    val primaryColor = theme.dotColors[0]
    val accentColor = theme.accentColor
    
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Level
            CompactStat(
                label = "LEVEL",
                value = "$level",
                color = primaryColor
            )
            
            // Score
            CompactStat(
                label = "SCORE",
                value = "$score",
                color = primaryColor
            )
            
            // Moves
            CompactStat(
                label = "MOVES",
                value = "$movesLeft",
                color = if (movesLeft <= 3) Color(0xFFFF3366) else primaryColor
            )
        }
        
        Spacer(modifier = Modifier.height(12.dp))
        
        // Character Avatar
        if (characterRes != null) {
            Box(
                modifier = Modifier
                    .size(80.dp),
                contentAlignment = Alignment.Center
            ) {
                // Outer glow
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .background(
                            brush = Brush.radialGradient(
                                colors = listOf(
                                    primaryColor.copy(alpha = 0.3f),
                                    Color.Transparent
                                )
                            ),
                            shape = CircleShape
                        )
                        .blur(12.dp)
                )
                
                // Main container
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .background(
                            brush = Brush.verticalGradient(
                                colors = listOf(
                                    Color.White.copy(0.25f),
                                    Color.White.copy(0.15f)
                                )
                            ),
                            shape = CircleShape
                        )
                        .border(
                            width = 2.dp,
                            brush = Brush.verticalGradient(
                                colors = listOf(
                                    primaryColor.copy(0.6f),
                                    accentColor.copy(0.4f)
                                )
                            ),
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(characterRes),
                        contentDescription = "Character",
                        modifier = Modifier
                            .size(64.dp)
                            .scale(1.1f)
                    )
                }
            }
        }
    }
}


@Composable
private fun CompactStat(
    label: String,
    value: String,
    color: Color
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(80.dp)
    ) {
        // Value
        Box(contentAlignment = Alignment.Center) {
            // Glow
            Text(
                text = value,
                color = color.copy(alpha = 0.5f),
                fontSize = 24.sp,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier.blur(6.dp)
            )
            Text(
                text = value,
                color = color,
                fontSize = 24.sp,
                fontWeight = FontWeight.ExtraBold
            )
        }
        
        Spacer(modifier = Modifier.height(2.dp))
        
        // Label
        Text(
            text = label,
            color = Color.White.copy(alpha = 0.6f),
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp
        )
    }
}
