package com.yupi.read.ui.theme.tokens

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp

/**
 * Semantic Design Tokens
 * Context-aware tokens that map primitive values to specific use cases
 * Now supports both light and dark themes with high contrast
 */
object SemanticTokens {
    
    // ============================================
    // SEMANTIC COLORS - LIGHT THEME
    // ============================================
    
    object LightColors {
        // Background - menggunakan base color dengan opacity
        val backgroundPrimary = PrimitiveTokens.Colors.White
        val backgroundSecondary = PrimitiveTokens.Colors.White.copy(alpha = 0.96f)
        val backgroundTertiary = PrimitiveTokens.Colors.StoneGray.copy(alpha = 0.1f)
        val backgroundElevated = PrimitiveTokens.Colors.White
        
        // Surface (Cards, Sheets) - menggunakan opacity untuk consistency
        val surfacePrimary = PrimitiveTokens.Colors.White
        val surfaceSecondary = PrimitiveTokens.Colors.White.copy(alpha = 0.98f)
        val surfaceHover = PrimitiveTokens.Colors.DeepNavy.copy(alpha = 0.04f)
        val surfacePressed = PrimitiveTokens.Colors.DeepNavy.copy(alpha = 0.08f)
        val surfaceDisabled = PrimitiveTokens.Colors.DeepNavy.copy(alpha = 0.05f)
        
        // Border - menggunakan opacity
        val borderPrimary = PrimitiveTokens.Colors.DeepNavy.copy(alpha = 0.15f)
        val borderSecondary = PrimitiveTokens.Colors.DeepNavy.copy(alpha = 0.10f)
        val borderSubtle = PrimitiveTokens.Colors.DeepNavy.copy(alpha = 0.06f)
        val borderFocus = Color(0xFF7C3AED)
        val borderError = Color(0xFFDC2626)
        
        // Text - kontras tinggi untuk readability
        val textPrimary = Color(0xFF0A0F1A)  // Hampir hitam untuk kontras maksimal
        val textSecondary = Color(0xFF374151)  // Dark gray - kontras ratio 7:1
        val textTertiary = Color(0xFF6B7280)   // Medium gray - kontras ratio 4.5:1
        val textDisabled = Color(0xFF9CA3AF)   // Light gray
        val textOnAccent = PrimitiveTokens.Colors.White
        val textCaption = Color(0xFF7C3AED)
        
        // Accent - vibrant dan kontras
        val accentPrimary = Color(0xFF7C3AED)  // Vibrant purple
        val accentSecondary = Color(0xFF059669) // Darker green untuk kontras
        val accentHover = Color(0xFF6D28D9)
        val accentPressed = Color(0xFF5B21B6)
        val accentSubtle = Color(0xFF7C3AED).copy(alpha = 0.10f)  // Menggunakan opacity
        
        // Interactive
        val interactivePrimary = Color(0xFF7C3AED)
        val interactiveSecondary = Color(0xFF059669)
        val interactiveHover = Color(0xFF6D28D9)
        val interactivePressed = Color(0xFF5B21B6)
        val interactiveDisabled = PrimitiveTokens.Colors.DeepNavy.copy(alpha = 0.20f)
        
        // Status - kontras tinggi
        val statusSuccess = Color(0xFF059669)  // Darker green
        val statusWarning = Color(0xFFD97706)  // Darker orange
        val statusError = Color(0xFFDC2626)    // Darker red
        val statusInfo = Color(0xFF2563EB)     // Darker blue
        
        // Shadow - menggunakan opacity
        val shadowSubtle = PrimitiveTokens.Colors.Black.copy(alpha = 0.05f)
        val shadowMedium = PrimitiveTokens.Colors.Black.copy(alpha = 0.10f)
        val shadowStrong = PrimitiveTokens.Colors.Black.copy(alpha = 0.20f)
        
        // Overlay - menggunakan opacity
        val overlayLight = PrimitiveTokens.Colors.Black.copy(alpha = 0.10f)
        val overlayMedium = PrimitiveTokens.Colors.Black.copy(alpha = 0.30f)
        val overlayHeavy = PrimitiveTokens.Colors.Black.copy(alpha = 0.50f)
    }
    
    // ============================================
    // SEMANTIC COLORS - DARK THEME
    // ============================================
    
    object DarkColors {
        // Background - menggunakan base color dengan opacity
        val backgroundPrimary = PrimitiveTokens.Colors.DarkBackground
        val backgroundSecondary = PrimitiveTokens.Colors.DarkBackground.copy(alpha = 0.95f)
        val backgroundTertiary = PrimitiveTokens.Colors.White.copy(alpha = 0.05f)
        val backgroundElevated = PrimitiveTokens.Colors.DarkSurface
        
        // Surface (Cards, Sheets) - menggunakan opacity untuk consistency
        val surfacePrimary = PrimitiveTokens.Colors.DarkSurface
        val surfaceSecondary = PrimitiveTokens.Colors.DarkSurfaceVariant
        val surfaceHover = PrimitiveTokens.Colors.White.copy(alpha = 0.08f)
        val surfacePressed = PrimitiveTokens.Colors.White.copy(alpha = 0.12f)
        val surfaceDisabled = PrimitiveTokens.Colors.White.copy(alpha = 0.05f)
        
        // Border - menggunakan opacity
        val borderPrimary = PrimitiveTokens.Colors.White.copy(alpha = 0.15f)
        val borderSecondary = PrimitiveTokens.Colors.White.copy(alpha = 0.10f)
        val borderSubtle = PrimitiveTokens.Colors.White.copy(alpha = 0.06f)
        val borderFocus = Color(0xFFA78BFA)
        val borderError = Color(0xFFF87171)
        
        // Text - kontras tinggi untuk dark theme
        val textPrimary = Color(0xFFF5F5F5)  // Hampir putih untuk kontras maksimal
        val textSecondary = Color(0xFFD1D5DB)  // Light gray - kontras ratio 7:1
        val textTertiary = Color(0xFF9CA3AF)   // Medium gray - kontras ratio 4.5:1
        val textDisabled = Color(0xFF6B7280)   // Darker gray
        val textOnAccent = PrimitiveTokens.Colors.White
        val textCaption = Color(0xFFC4B5FD)
        
        // Accent - lighter untuk visibility di dark theme
        val accentPrimary = Color(0xFFA78BFA)  // Lighter purple
        val accentSecondary = Color(0xFF34D399) // Lighter green
        val accentHover = Color(0xFFC4B5FD)
        val accentPressed = Color(0xFF8B5CF6)
        val accentSubtle = Color(0xFFA78BFA).copy(alpha = 0.15f)  // Menggunakan opacity
        
        // Interactive
        val interactivePrimary = Color(0xFFA78BFA)
        val interactiveSecondary = Color(0xFF34D399)
        val interactiveHover = Color(0xFFC4B5FD)
        val interactivePressed = Color(0xFF8B5CF6)
        val interactiveDisabled = PrimitiveTokens.Colors.White.copy(alpha = 0.20f)
        
        // Status - kontras tinggi untuk dark theme
        val statusSuccess = Color(0xFF34D399)  // Lighter green
        val statusWarning = Color(0xFFFBBF24)  // Lighter yellow
        val statusError = Color(0xFFF87171)    // Lighter red
        val statusInfo = Color(0xFF60A5FA)     // Lighter blue
        
        // Shadow - untuk dark theme gunakan subtle highlights
        val shadowSubtle = PrimitiveTokens.Colors.White.copy(alpha = 0.03f)
        val shadowMedium = PrimitiveTokens.Colors.White.copy(alpha = 0.06f)
        val shadowStrong = PrimitiveTokens.Colors.White.copy(alpha = 0.10f)
        
        // Overlay - menggunakan opacity
        val overlayLight = PrimitiveTokens.Colors.Black.copy(alpha = 0.30f)
        val overlayMedium = PrimitiveTokens.Colors.Black.copy(alpha = 0.50f)
        val overlayHeavy = PrimitiveTokens.Colors.Black.copy(alpha = 0.70f)
    }
    
    // ============================================
    // ACTIVE COLORS (Will be set based on theme)
    // ============================================
    
    object Colors {
        // These will be dynamically assigned in Theme.kt
        var backgroundPrimary = LightColors.backgroundPrimary
        var backgroundSecondary = LightColors.backgroundSecondary
        var backgroundTertiary = LightColors.backgroundTertiary
        var backgroundElevated = LightColors.backgroundElevated
        
        var surfacePrimary = LightColors.surfacePrimary
        var surfaceSecondary = LightColors.surfaceSecondary
        var surfaceHover = LightColors.surfaceHover
        var surfacePressed = LightColors.surfacePressed
        var surfaceDisabled = LightColors.surfaceDisabled
        
        var borderPrimary = LightColors.borderPrimary
        var borderSecondary = LightColors.borderSecondary
        var borderSubtle = LightColors.borderSubtle
        var borderFocus = LightColors.borderFocus
        var borderError = LightColors.borderError
        
        var textPrimary = LightColors.textPrimary
        var textSecondary = LightColors.textSecondary
        var textTertiary = LightColors.textTertiary
        var textDisabled = LightColors.textDisabled
        var textOnAccent = LightColors.textOnAccent
        var textCaption = LightColors.textCaption
        
        var accentPrimary = LightColors.accentPrimary
        var accentSecondary = LightColors.accentSecondary
        var accentHover = LightColors.accentHover
        var accentPressed = LightColors.accentPressed
        var accentSubtle = LightColors.accentSubtle
        
        var interactivePrimary = LightColors.interactivePrimary
        var interactiveSecondary = LightColors.interactiveSecondary
        var interactiveHover = LightColors.interactiveHover
        var interactivePressed = LightColors.interactivePressed
        var interactiveDisabled = LightColors.interactiveDisabled
        
        var statusSuccess = LightColors.statusSuccess
        var statusWarning = LightColors.statusWarning
        var statusError = LightColors.statusError
        var statusInfo = LightColors.statusInfo
        
        var shadowSubtle = LightColors.shadowSubtle
        var shadowMedium = LightColors.shadowMedium
        var shadowStrong = LightColors.shadowStrong
        
        var overlayLight = LightColors.overlayLight
        var overlayMedium = LightColors.overlayMedium
        var overlayHeavy = LightColors.overlayHeavy
    }
    
    // ============================================
    // SEMANTIC SPACING
    // ============================================
    
    object Spacing {
        // Direct primitive mappings (for convenience)
        val XXS: Dp = PrimitiveTokens.Spacing.XXS               // 4dp
        val XS: Dp = PrimitiveTokens.Spacing.XS                 // 8dp
        val SM: Dp = PrimitiveTokens.Spacing.SM                 // 12dp
        val MD: Dp = PrimitiveTokens.Spacing.MD                 // 16dp
        val LG: Dp = PrimitiveTokens.Spacing.LG                 // 24dp
        val XL: Dp = PrimitiveTokens.Spacing.XL                 // 32dp
        
        // Layout
        val layoutMargin: Dp = PrimitiveTokens.Spacing.LG        // 24pt margins
        val layoutPadding: Dp = PrimitiveTokens.Spacing.MD       // 16pt padding
        val layoutGap: Dp = PrimitiveTokens.Spacing.MD           // 16pt gap between elements
        val layoutSectionGap: Dp = PrimitiveTokens.Spacing.XL    // 32pt between sections
        
        // Component
        val componentPaddingSmall: Dp = PrimitiveTokens.Spacing.XS
        val componentPaddingMedium: Dp = PrimitiveTokens.Spacing.MD
        val componentPaddingLarge: Dp = PrimitiveTokens.Spacing.LG
        val componentGap: Dp = PrimitiveTokens.Spacing.XS
        
        // Card
        val cardPadding: Dp = PrimitiveTokens.Spacing.LG
        val cardGap: Dp = PrimitiveTokens.Spacing.MD
        val cardMargin: Dp = PrimitiveTokens.Spacing.LG          // Abundant whitespace
        
        // List
        val listItemPadding: Dp = PrimitiveTokens.Spacing.MD
        val listItemGap: Dp = PrimitiveTokens.Spacing.SM
        val listSectionGap: Dp = PrimitiveTokens.Spacing.LG
        
        // Button
        val buttonPaddingHorizontal: Dp = PrimitiveTokens.Spacing.LG
        val buttonPaddingVertical: Dp = PrimitiveTokens.Spacing.SM
        val buttonGap: Dp = PrimitiveTokens.Spacing.XS
    }
    
    // ============================================
    // SEMANTIC BORDER RADIUS
    // ============================================
    
    object BorderRadius {
        val card: Dp = PrimitiveTokens.BorderRadius.LG           // 16px signature paper card
        val button: Dp = PrimitiveTokens.BorderRadius.MD         // 12px
        val input: Dp = PrimitiveTokens.BorderRadius.SM          // 8px
        val chip: Dp = PrimitiveTokens.BorderRadius.Round        // Fully rounded
        val dialog: Dp = PrimitiveTokens.BorderRadius.XL         // 20px
        val bottomSheet: Dp = PrimitiveTokens.BorderRadius.XL    // 20px
        val image: Dp = PrimitiveTokens.BorderRadius.MD          // 12px
    }
    
    // ============================================
    // SEMANTIC ELEVATION
    // ============================================
    
    object Elevation {
        val card: Dp = PrimitiveTokens.Elevation.Level2          // Floating paper texture
        val cardHover: Dp = PrimitiveTokens.Elevation.Level3
        val dialog: Dp = PrimitiveTokens.Elevation.Level4
        val fab: Dp = PrimitiveTokens.Elevation.Level5
        val bottomSheet: Dp = PrimitiveTokens.Elevation.Level3
    }
    
    // ============================================
    // SEMANTIC OPACITY
    // ============================================
    
    object Opacity {
        const val disabled = PrimitiveTokens.Opacity.Medium
        const val hover = PrimitiveTokens.Opacity.Faint
        const val pressed = PrimitiveTokens.Opacity.Light
        const val shadow = PrimitiveTokens.Opacity.Subtle        // rgba(0,0,0,0.03)
    }
    
    // ============================================
    // SEMANTIC BORDER WIDTH
    // ============================================
    
    object BorderWidth {
        val default: Dp = PrimitiveTokens.BorderWidth.Thin
        val focus: Dp = PrimitiveTokens.BorderWidth.Medium
        val thick: Dp = PrimitiveTokens.BorderWidth.Thick
    }
    
    // ============================================
    // SEMANTIC ICON SIZES
    // ============================================
    
    object IconSize {
        val small: Dp = PrimitiveTokens.IconSize.SM              // 20dp
        val medium: Dp = PrimitiveTokens.IconSize.MD             // 24dp
        val large: Dp = PrimitiveTokens.IconSize.LG              // 32dp
        val extraLarge: Dp = PrimitiveTokens.IconSize.XL         // 40dp
    }
    
    // ============================================
    // SEMANTIC DURATIONS
    // ============================================
    
    object Duration {
        const val fadeIn = PrimitiveTokens.Duration.Fast         // 150ms signature
        const val fadeOut = PrimitiveTokens.Duration.Fast        // 150ms
        const val scaleIn = PrimitiveTokens.Duration.Fast        // 150ms
        const val scaleOut = PrimitiveTokens.Duration.Fast       // 150ms
        const val slideIn = PrimitiveTokens.Duration.Normal      // 200ms
        const val slideOut = PrimitiveTokens.Duration.Normal     // 200ms
        const val crossDissolve = PrimitiveTokens.Duration.Moderate // 300ms navigation
        const val progressUpdate = PrimitiveTokens.Duration.Slow // 400ms smooth counter
    }
}
