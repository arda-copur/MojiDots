package com.example.mojidots.core.ui.theme

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.example.mojidots.core.ui.theme.GameTheme

@Composable
fun ThemeDecorations(theme: GameTheme, modifier: Modifier = Modifier) {
    when (theme) {
        is GameTheme.Space -> SpaceDecoration(modifier)
        is GameTheme.ModSynth -> ModSynthDecoration(modifier)
        is GameTheme.Desert -> DesertDecoration(modifier)
        is GameTheme.Candy -> CandyDecoration(modifier)
        is GameTheme.Ocean -> OceanDecoration(modifier)
        is GameTheme.Cyber -> CyberDecoration(modifier)
    }
}

@Composable
fun SpaceDecoration(modifier: Modifier) {
    // Draw some stars or planetary rings
    Canvas(modifier = modifier.fillMaxWidth().height(100.dp)) {
        val width = size.width
        val height = size.height
        
        // Ring
        drawCircle(
            color = Color.White.copy(alpha = 0.1f),
            center = Offset(width * 0.8f, height * 0.8f),
            radius = 100.dp.toPx(),
            style = Stroke(width = 2.dp.toPx())
        )
        
        // Stars
        drawCircle(Color.White.copy(alpha = 0.5f), radius = 2.dp.toPx(), center = Offset(width * 0.1f, height * 0.2f))
        drawCircle(Color.White.copy(alpha = 0.3f), radius = 3.dp.toPx(), center = Offset(width * 0.5f, height * 0.5f))
        drawCircle(Color.White.copy(alpha = 0.6f), radius = 2.dp.toPx(), center = Offset(width * 0.9f, height * 0.1f))
    }
}

@Composable
fun ModSynthDecoration(modifier: Modifier) {
    // Draw synth knobs or waves
    Canvas(modifier = modifier.fillMaxWidth().height(100.dp)) {
        val width = size.width
        val height = size.height
        
        val path = Path().apply {
            moveTo(0f, height * 0.5f)
            cubicTo(
                width * 0.25f, height * 0.2f,
                width * 0.75f, height * 0.8f,
                width, height * 0.5f
            )
        }
        
        drawPath(
            path = path,
            color = Color.White.copy(alpha = 0.2f),
            style = Stroke(width = 4.dp.toPx())
        )
        
        // Knobs
        drawCircle(Color.Black.copy(alpha = 0.3f), radius = 20.dp.toPx(), center = Offset(width * 0.2f, height * 0.8f))
        drawCircle(Color.Black.copy(alpha = 0.3f), radius = 20.dp.toPx(), center = Offset(width * 0.5f, height * 0.8f))
        drawCircle(Color.Black.copy(alpha = 0.3f), radius = 20.dp.toPx(), center = Offset(width * 0.8f, height * 0.8f))
    }
}

@Composable
fun DesertDecoration(modifier: Modifier) {
    // Draw dunes
    Canvas(modifier = modifier.fillMaxWidth().height(100.dp)) {
        val width = size.width
        val height = size.height
        
        val dunePath = Path().apply {
            moveTo(0f, height)
            lineTo(0f, height * 0.6f)
            quadraticBezierTo(width * 0.3f, height * 0.4f, width * 0.6f, height * 0.7f)
            quadraticBezierTo(width * 0.8f, height * 0.9f, width, height * 0.6f)
            lineTo(width, height)
            close()
        }
        
        drawPath(
            path = dunePath,
            color = Color(0xFFD97706).copy(alpha = 0.4f) // Sand color
        )
    }
    }


@Composable
fun CandyDecoration(modifier: Modifier) {
    Canvas(modifier = modifier.fillMaxWidth().height(100.dp)) {
        val width = size.width
        val height = size.height
        
        // Lollipops
        drawCircle(Color.White.copy(alpha = 0.3f), radius = 15.dp.toPx(), center = Offset(width * 0.2f, height * 0.6f))
        drawLine(Color.White.copy(alpha = 0.3f), start = Offset(width * 0.2f, height * 0.6f), end = Offset(width * 0.2f, height), strokeWidth = 4.dp.toPx())
        
        drawCircle(Color.White.copy(alpha = 0.3f), radius = 20.dp.toPx(), center = Offset(width * 0.8f, height * 0.5f))
        drawLine(Color.White.copy(alpha = 0.3f), start = Offset(width * 0.8f, height * 0.5f), end = Offset(width * 0.8f, height), strokeWidth = 4.dp.toPx())
    }
}

@Composable
fun OceanDecoration(modifier: Modifier) {
    Canvas(modifier = modifier.fillMaxWidth().height(100.dp)) {
        val width = size.width
        val height = size.height
        
        // Bubbles
        drawCircle(Color.White.copy(alpha = 0.2f), radius = 8.dp.toPx(), center = Offset(width * 0.3f, height * 0.8f))
        drawCircle(Color.White.copy(alpha = 0.15f), radius = 12.dp.toPx(), center = Offset(width * 0.4f, height * 0.6f))
        drawCircle(Color.White.copy(alpha = 0.1f), radius = 6.dp.toPx(), center = Offset(width * 0.35f, height * 0.4f))
        
        // Wave at bottom
        val wavePath = Path().apply {
            moveTo(0f, height)
            lineTo(0f, height * 0.8f)
            cubicTo(width * 0.3f, height * 0.7f, width * 0.7f, height * 0.9f, width, height * 0.8f)
            lineTo(width, height)
            close()
        }
        drawPath(path = wavePath, color = Color.White.copy(alpha = 0.1f))
    }
}

@Composable
fun CyberDecoration(modifier: Modifier) {
    Canvas(modifier = modifier.fillMaxWidth().height(100.dp)) {
        val width = size.width
        val height = size.height
        
        // Grid lines
        val step = 40.dp.toPx()
        for (x in 0..width.toInt() step step.toInt()) {
            drawLine(
                color = Color.White.copy(alpha = 0.1f),
                start = Offset(x.toFloat(), height),
                end = Offset(x.toFloat() + (width/2 - x.toFloat()) * 0.5f, height * 0.5f),
                strokeWidth = 1.dp.toPx()
            )
        }
        
        // Horizontal horizon line
        drawLine(
            color = Color.White.copy(alpha = 0.2f),
            start = Offset(0f, height * 0.5f),
            end = Offset(width, height * 0.5f),
            strokeWidth = 2.dp.toPx()
        )
    }
}
