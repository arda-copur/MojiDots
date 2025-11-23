package com.example.mojidots.feature.game.presentation.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import kotlinx.coroutines.delay
import kotlin.random.Random

data class Particle(
    val id: Int,
    val color: Color,
    val startX: Float,
    val startY: Float,
    val angle: Float,
    val speed: Float
)

@Composable
fun ParticleExplosion(
    trigger: Long,
    x: Float,
    y: Float,
    color: Color
) {
    val particles = remember(trigger) {
        if (trigger == 0L) emptyList()
        else List(8) {
            Particle(
                id = it,
                color = color,
                startX = x,
                startY = y,
                angle = Random.nextFloat() * 360f,
                speed = Random.nextFloat() * 10f + 5f
            )
        }
    }

    if (particles.isNotEmpty()) {
        val transition = updateTransition(targetState = true, label = "explosion")
        val progress by transition.animateFloat(
            transitionSpec = { tween(500, easing = LinearOutSlowInEasing) },
            label = "progress"
        ) { if (it) 1f else 0f }
        
        val alpha by transition.animateFloat(
            transitionSpec = { tween(500) },
            label = "alpha"
        ) { if (it) 0f else 1f }

        Canvas(modifier = Modifier.fillMaxSize()) {
            particles.forEach { particle ->
                val rad = Math.toRadians(particle.angle.toDouble())
                val dx = (Math.cos(rad) * particle.speed * progress * 50).toFloat()
                val dy = (Math.sin(rad) * particle.speed * progress * 50).toFloat()
                
                drawCircle(
                    color = particle.color.copy(alpha = alpha),
                    radius = 8f * (1f - progress),
                    center = Offset(particle.startX + dx, particle.startY + dy)
                )
            }
        }
    }
}
