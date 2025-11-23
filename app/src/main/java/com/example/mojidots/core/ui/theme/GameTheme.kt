package com.example.mojidots.core.ui.theme

import androidx.compose.ui.graphics.Color

sealed class GameTheme(
    val name: String,
    val backgroundColor: Color,
    val accentColor: Color,
    val dotColors: List<Color>
) {

    // 🌌 SPACE — Cosmic Neon (High Contrast)
    data object Space : GameTheme(
        name = "Space",
        backgroundColor = Color(0xFF0A0E1A),
        accentColor = Color(0xFF00D9FF),
        dotColors = listOf(
            Color(0xFF00D9FF),
            Color(0xFFFF006E),
            Color(0xFF39FF14),
            Color(0xFFFF6B35),
            Color(0xFFB565D8),
            Color(0xFFFFFFFF)
        )
    )

    // 🎛️ MOD SYNTH — Retro Synthwave (Vibrant)
    data object ModSynth : GameTheme(
        name = "Mod Synth",
        backgroundColor = Color(0xFF1A0F1F),
        accentColor = Color(0xFFFF10F0),
        dotColors = listOf(
            Color(0xFF00F0FF),
            Color(0xFFFF10F0),
            Color(0xFFFFE700),
            Color(0xFF9D00FF),
            Color(0xFFFF6600),
            Color(0xFF00FFB3)
        )
    )

    // 🏜️ DESERT — Warm Earthy (Rich Tones)
    data object Desert : GameTheme(
        name = "Desert",
        backgroundColor = Color(0xFF1F1410),
        accentColor = Color(0xFFE07A5F),
        dotColors = listOf(
            Color(0xFFE07A5F),
            Color(0xFFF4A261),
            Color(0xFF81B29A),
            Color(0xFF3D5A80),
            Color(0xFFF2CC8F),
            Color(0xFFC1666B)
        )
    )

    // 🍬 CANDY — Sweet Vibrant (Saturated)
    data object Candy : GameTheme(
        name = "Candy",
        backgroundColor = Color(0xFFFFE5F0),
        accentColor = Color(0xFFFF69B4),
        dotColors = listOf(
            Color(0xFFFF69B4),
            Color(0xFF98FF98),
            Color(0xFFFFF44F),
            Color(0xFF9B59B6),
            Color(0xFFFFB347),
            Color(0xFFFF6B9D)
        )
    )

    // 🌊 OCEAN — Aquatic Cool (Deep Blues)
    data object Ocean : GameTheme(
        name = "Ocean",
        backgroundColor = Color(0xFF001F2E),
        accentColor = Color(0xFF40E0D0),
        dotColors = listOf(
            Color(0xFF0077BE),
            Color(0xFFFF7F50),
            Color(0xFF40E0D0),
            Color(0xFF2E8B57),
            Color(0xFFF0EAD6),
            Color(0xFFFF8C42)
        )
    )

    // ⚡ CYBER — Neon Tech (Electric)
    data object Cyber : GameTheme(
        name = "Cyber",
        backgroundColor = Color(0xFF050510),
        accentColor = Color(0xFF39FF14),
        dotColors = listOf(
            Color(0xFF39FF14),
            Color(0xFFFF10F0),
            Color(0xFF00FFFF),
            Color(0xFF00FF41),
            Color(0xFFFF6600),
            Color(0xFFBF40BF)
        )
    )
}
