package com.yupi.read.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import com.yupi.read.ui.theme.tokens.SemanticTokens
import com.yupi.read.utils.ThemeManager

/**
 * Yupiread Theme
 * 
 * Supports both light and dark themes with high contrast
 * - Light: Pure whites + vibrant accents for clarity
 * - Dark: Deep blacks + softer accents for comfort
 * - Optimized for reading and content consumption
 */

private val LightColorScheme = lightColorScheme(
    primary = SemanticTokens.LightColors.accentPrimary,
    onPrimary = SemanticTokens.LightColors.textOnAccent,
    primaryContainer = SemanticTokens.LightColors.accentSubtle,
    onPrimaryContainer = SemanticTokens.LightColors.textPrimary,
    
    secondary = SemanticTokens.LightColors.accentSecondary,
    onSecondary = SemanticTokens.LightColors.textOnAccent,
    secondaryContainer = SemanticTokens.LightColors.accentSubtle,
    onSecondaryContainer = SemanticTokens.LightColors.textPrimary,
    
    background = SemanticTokens.LightColors.backgroundPrimary,
    onBackground = SemanticTokens.LightColors.textPrimary,
    
    surface = SemanticTokens.LightColors.surfacePrimary,
    onSurface = SemanticTokens.LightColors.textPrimary,
    
    surfaceVariant = SemanticTokens.LightColors.surfaceSecondary,
    onSurfaceVariant = SemanticTokens.LightColors.textSecondary,
    
    error = SemanticTokens.LightColors.statusError,
    onError = SemanticTokens.LightColors.textOnAccent,
    
    outline = SemanticTokens.LightColors.borderPrimary,
    outlineVariant = SemanticTokens.LightColors.borderSubtle,
    
    scrim = SemanticTokens.LightColors.overlayHeavy,
    
    inverseSurface = SemanticTokens.LightColors.textPrimary,
    inverseOnSurface = SemanticTokens.LightColors.surfacePrimary,
    inversePrimary = SemanticTokens.LightColors.accentPrimary,
    
    surfaceTint = SemanticTokens.LightColors.accentPrimary
)

private val DarkColorScheme = darkColorScheme(
    primary = SemanticTokens.DarkColors.accentPrimary,
    onPrimary = SemanticTokens.DarkColors.textOnAccent,
    primaryContainer = SemanticTokens.DarkColors.accentSubtle,
    onPrimaryContainer = SemanticTokens.DarkColors.textPrimary,
    
    secondary = SemanticTokens.DarkColors.accentSecondary,
    onSecondary = SemanticTokens.DarkColors.textOnAccent,
    secondaryContainer = SemanticTokens.DarkColors.accentSubtle,
    onSecondaryContainer = SemanticTokens.DarkColors.textPrimary,
    
    background = SemanticTokens.DarkColors.backgroundPrimary,
    onBackground = SemanticTokens.DarkColors.textPrimary,
    
    surface = SemanticTokens.DarkColors.surfacePrimary,
    onSurface = SemanticTokens.DarkColors.textPrimary,
    
    surfaceVariant = SemanticTokens.DarkColors.surfaceSecondary,
    onSurfaceVariant = SemanticTokens.DarkColors.textSecondary,
    
    error = SemanticTokens.DarkColors.statusError,
    onError = SemanticTokens.DarkColors.textOnAccent,
    
    outline = SemanticTokens.DarkColors.borderPrimary,
    outlineVariant = SemanticTokens.DarkColors.borderSubtle,
    
    scrim = SemanticTokens.DarkColors.overlayHeavy,
    
    inverseSurface = SemanticTokens.DarkColors.textPrimary,
    inverseOnSurface = SemanticTokens.DarkColors.surfacePrimary,
    inversePrimary = SemanticTokens.DarkColors.accentPrimary,
    
    surfaceTint = SemanticTokens.DarkColors.accentPrimary
)

@Composable
fun YupireadTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val context = LocalContext.current
    val isDarkModeEnabled by ThemeManager.isDarkMode(context).collectAsState(initial = darkTheme)
    val configuration = LocalConfiguration.current
    
    // Track locale changes to force recomposition
    val currentLocale = configuration.locales[0]
    
    // Select color scheme based on theme preference
    val colorScheme = if (isDarkModeEnabled) {
        // Update ALL SemanticTokens.Colors for dark theme
        SemanticTokens.Colors.apply {
            backgroundPrimary = SemanticTokens.DarkColors.backgroundPrimary
            backgroundSecondary = SemanticTokens.DarkColors.backgroundSecondary
            backgroundTertiary = SemanticTokens.DarkColors.backgroundTertiary
            backgroundElevated = SemanticTokens.DarkColors.backgroundElevated
            
            surfacePrimary = SemanticTokens.DarkColors.surfacePrimary
            surfaceSecondary = SemanticTokens.DarkColors.surfaceSecondary
            surfaceHover = SemanticTokens.DarkColors.surfaceHover
            surfacePressed = SemanticTokens.DarkColors.surfacePressed
            surfaceDisabled = SemanticTokens.DarkColors.surfaceDisabled
            
            borderPrimary = SemanticTokens.DarkColors.borderPrimary
            borderSecondary = SemanticTokens.DarkColors.borderSecondary
            borderSubtle = SemanticTokens.DarkColors.borderSubtle
            borderFocus = SemanticTokens.DarkColors.borderFocus
            borderError = SemanticTokens.DarkColors.borderError
            
            textPrimary = SemanticTokens.DarkColors.textPrimary
            textSecondary = SemanticTokens.DarkColors.textSecondary
            textTertiary = SemanticTokens.DarkColors.textTertiary
            textDisabled = SemanticTokens.DarkColors.textDisabled
            textOnAccent = SemanticTokens.DarkColors.textOnAccent
            textCaption = SemanticTokens.DarkColors.textCaption
            
            accentPrimary = SemanticTokens.DarkColors.accentPrimary
            accentSecondary = SemanticTokens.DarkColors.accentSecondary
            accentHover = SemanticTokens.DarkColors.accentHover
            accentPressed = SemanticTokens.DarkColors.accentPressed
            accentSubtle = SemanticTokens.DarkColors.accentSubtle
            
            interactivePrimary = SemanticTokens.DarkColors.interactivePrimary
            interactiveSecondary = SemanticTokens.DarkColors.interactiveSecondary
            interactiveHover = SemanticTokens.DarkColors.interactiveHover
            interactivePressed = SemanticTokens.DarkColors.interactivePressed
            interactiveDisabled = SemanticTokens.DarkColors.interactiveDisabled
            
            statusSuccess = SemanticTokens.DarkColors.statusSuccess
            statusWarning = SemanticTokens.DarkColors.statusWarning
            statusError = SemanticTokens.DarkColors.statusError
            statusInfo = SemanticTokens.DarkColors.statusInfo
            
            shadowSubtle = SemanticTokens.DarkColors.shadowSubtle
            shadowMedium = SemanticTokens.DarkColors.shadowMedium
            shadowStrong = SemanticTokens.DarkColors.shadowStrong
            
            overlayLight = SemanticTokens.DarkColors.overlayLight
            overlayMedium = SemanticTokens.DarkColors.overlayMedium
            overlayHeavy = SemanticTokens.DarkColors.overlayHeavy
        }
        DarkColorScheme
    } else {
        // Update ALL SemanticTokens.Colors for light theme
        SemanticTokens.Colors.apply {
            backgroundPrimary = SemanticTokens.LightColors.backgroundPrimary
            backgroundSecondary = SemanticTokens.LightColors.backgroundSecondary
            backgroundTertiary = SemanticTokens.LightColors.backgroundTertiary
            backgroundElevated = SemanticTokens.LightColors.backgroundElevated
            
            surfacePrimary = SemanticTokens.LightColors.surfacePrimary
            surfaceSecondary = SemanticTokens.LightColors.surfaceSecondary
            surfaceHover = SemanticTokens.LightColors.surfaceHover
            surfacePressed = SemanticTokens.LightColors.surfacePressed
            surfaceDisabled = SemanticTokens.LightColors.surfaceDisabled
            
            borderPrimary = SemanticTokens.LightColors.borderPrimary
            borderSecondary = SemanticTokens.LightColors.borderSecondary
            borderSubtle = SemanticTokens.LightColors.borderSubtle
            borderFocus = SemanticTokens.LightColors.borderFocus
            borderError = SemanticTokens.LightColors.borderError
            
            textPrimary = SemanticTokens.LightColors.textPrimary
            textSecondary = SemanticTokens.LightColors.textSecondary
            textTertiary = SemanticTokens.LightColors.textTertiary
            textDisabled = SemanticTokens.LightColors.textDisabled
            textOnAccent = SemanticTokens.LightColors.textOnAccent
            textCaption = SemanticTokens.LightColors.textCaption
            
            accentPrimary = SemanticTokens.LightColors.accentPrimary
            accentSecondary = SemanticTokens.LightColors.accentSecondary
            accentHover = SemanticTokens.LightColors.accentHover
            accentPressed = SemanticTokens.LightColors.accentPressed
            accentSubtle = SemanticTokens.LightColors.accentSubtle
            
            interactivePrimary = SemanticTokens.LightColors.interactivePrimary
            interactiveSecondary = SemanticTokens.LightColors.interactiveSecondary
            interactiveHover = SemanticTokens.LightColors.interactiveHover
            interactivePressed = SemanticTokens.LightColors.interactivePressed
            interactiveDisabled = SemanticTokens.LightColors.interactiveDisabled
            
            statusSuccess = SemanticTokens.LightColors.statusSuccess
            statusWarning = SemanticTokens.LightColors.statusWarning
            statusError = SemanticTokens.LightColors.statusError
            statusInfo = SemanticTokens.LightColors.statusInfo
            
            shadowSubtle = SemanticTokens.LightColors.shadowSubtle
            shadowMedium = SemanticTokens.LightColors.shadowMedium
            shadowStrong = SemanticTokens.LightColors.shadowStrong
            
            overlayLight = SemanticTokens.LightColors.overlayLight
            overlayMedium = SemanticTokens.LightColors.overlayMedium
            overlayHeavy = SemanticTokens.LightColors.overlayHeavy
        }
        LightColorScheme
    }
    
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            window.navigationBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !isDarkModeEnabled
                isAppearanceLightNavigationBars = !isDarkModeEnabled
            }
        }
    }
    
    MaterialTheme(
        colorScheme = colorScheme,
        typography = YupiTypography,
        content = content
    )
}
