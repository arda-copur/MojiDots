package com.example.mojidots.feature.game.presentation.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun GameOverlay(
    isVictory: Boolean,
    score: Int,
    onRetry: () -> Unit,
    onNextLevel: () -> Unit,
    onMenu: () -> Unit,
    modifier: Modifier = Modifier
) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(100)
        visible = true
    }

    val alpha by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(400, easing = FastOutSlowInEasing),
        label = "overlayAlpha"
    )

    val scale by animateFloatAsState(
        targetValue = if (visible) 1f else 0.85f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "overlayScale"
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .alpha(alpha)
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color.Black.copy(alpha = 0.9f),
                        Color.Black.copy(alpha = 0.95f)
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .scale(scale)
                .padding(32.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (isVictory) "VICTORY!" else "GAME OVER",
                    color = if (isVictory) Color(0xFF2ECC71) else Color(0xFFE74C3C),
                    fontSize = 42.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 6.sp,
                    modifier = Modifier.blur(20.dp).alpha(0.6f)
                )
                // Main text
                Text(
                    text = if (isVictory) "VICTORY!" else "GAME OVER",
                    color = Color.White,
                    fontSize = 42.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 6.sp
                )
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            if (isVictory) {
                ScoreDisplay(score = score)
                Spacer(modifier = Modifier.height(48.dp))
            } else {
                Spacer(modifier = Modifier.height(24.dp))
            }
            
            // Buttons
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                PremiumButton(
                    text = "RETRY",
                    onClick = onRetry,
                    isPrimary = false
                )
                
                if (isVictory) {
                    PremiumButton(
                        text = "NEXT",
                        onClick = onNextLevel,
                        isPrimary = true
                    )
                } else {
                    PremiumButton(
                        text = "MENU",
                        onClick = onMenu,
                        isPrimary = false
                    )
                }
            }
        }
    }
}

@Composable
private fun ScoreDisplay(score: Int) {
    val infiniteTransition = rememberInfiniteTransition(label = "scorePulse")
    val scale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scoreScale"
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.scale(scale)
    ) {
        Text(
            text = "SCORE",
            color = Color.White.copy(alpha = 0.6f),
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 3.sp
        )
        Spacer(modifier = Modifier.height(8.dp))
        Box(
            contentAlignment = Alignment.Center
        ) {
            // Glow
            Text(
                text = "$score",
                color = Color(0xFF2ECC71),
                fontSize = 64.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.blur(16.dp).alpha(0.5f)
            )
            // Main text
            Text(
                text = "$score",
                color = Color(0xFF2ECC71),
                fontSize = 64.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun PremiumButton(
    text: String,
    onClick: () -> Unit,
    isPrimary: Boolean
) {
    val infiniteTransition = rememberInfiniteTransition(label = "buttonPulse")
    val scale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = if (isPrimary) 1.05f else 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "buttonScale"
    )

    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = if (isPrimary) 
                Color(0xFF2ECC71) 
            else 
                Color.White.copy(alpha = 0.15f)
        ),
        shape = RoundedCornerShape(50),
        modifier = Modifier
            .scale(scale)
            .height(56.dp)
            .widthIn(min = 120.dp),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = if (isPrimary) 8.dp else 0.dp
        )
    ) {
        Text(
            text = text,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 2.sp,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
    }
}
