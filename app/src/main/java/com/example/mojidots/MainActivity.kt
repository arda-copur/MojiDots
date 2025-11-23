package com.example.mojidots

import com.example.mojidots.core.navigation.AppNavHost
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.navigation.compose.rememberNavController
import com.example.mojidots.core.ui.theme.MojiDotsTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Enable edge-to-edge display
        enableEdgeToEdge()
        
        // Hide system bars
        WindowCompat.setDecorFitsSystemWindows(window, false)
        
        setContent {
            val view = LocalView.current
            
            // Hide system UI on composition
            DisposableEffect(Unit) {
                val windowInsetsController = WindowCompat.getInsetsController(window, view)
                
                // Configure immersive mode
                windowInsetsController.apply {
                    // Hide both status bar and navigation bar
                    hide(WindowInsetsCompat.Type.systemBars())
                    
                    // Set behavior: swipe from edge shows bars temporarily
                    systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
                }
                
                onDispose {
                    // Show bars when leaving
                    windowInsetsController.show(WindowInsetsCompat.Type.systemBars())
                }
            }
            
            MojiDotsTheme {
                val navController = rememberNavController()
                AppNavHost(navController = navController)
            }
        }
    }
}
