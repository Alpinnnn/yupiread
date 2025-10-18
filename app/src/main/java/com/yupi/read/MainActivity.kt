package com.yupi.read

import android.content.Context
import android.content.res.Configuration
import android.os.Bundle
import android.util.Log
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.core.os.LocaleListCompat
import com.yupi.read.ui.navigation.YupireadApp
import com.yupi.read.ui.theme.YupireadTheme
import com.yupi.read.ui.theme.tokens.SemanticTokens

/**
 * Main Activity for Yupiread
 * 
 * A mobile gallery and ebook application with:
 * - Dashboard with statistics
 * - Gallery with photo management
 * - Ebook library with reading progress
 * - User profile and settings
 * 
 * Design Philosophy:
 * - Soft pastels + whites = serenity and clarity
 * - Encourages longer reading sessions, relaxed browsing
 * - Floating paper textures with smooth transitions
 * - No abrupt movement — everything flows
 * 
 * Note: Uses AppCompatActivity (not ComponentActivity) to support
 * AppCompatDelegate.setApplicationLocales() for language switching.
 * This is required for per-app language preferences on Android 12 and lower.
 */
class MainActivity : AppCompatActivity() {
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        // Debug: Log current locale
        val currentLocale = AppCompatDelegate.getApplicationLocales()
        Log.d("MainActivity", "Current app locales: $currentLocale")
        Log.d("MainActivity", "Resources locale: ${resources.configuration.locales[0]}")
        
        setContent {
            YupireadTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = SemanticTokens.Colors.backgroundPrimary
                ) {
                    YupireadApp()
                }
            }
        }
    }
    
    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
        Log.d("MainActivity", "Configuration changed: ${newConfig.locales[0]}")
    }
}
