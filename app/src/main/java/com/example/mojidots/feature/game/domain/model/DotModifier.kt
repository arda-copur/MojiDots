package com.example.mojidots.feature.game.domain.model

enum class DotModifier {
    NORMAL,
    LOCKED,      // Needs to be unlocked by adjacent pops
    ANCHORED,    // Cannot fall with gravity
    FROZEN,      // Needs 2 pops to remove
    CHAINED,     // Connected to other dots
    BOMB,        // Pops surrounding dots
    COLOR_BOMB,  // Removes all dots of one color
    RAINBOW      // Matches any color
}
