package com.yupi.read.ui.theme.tokens

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Primitive Design Tokens
 * Foundation layer - raw values that don't change based on context
 */
object PrimitiveTokens {
    
    // ============================================
    // COLOR PRIMITIVES
    // ============================================
    
    object Colors {
        // Light Theme Colors (Higher Contrast)
        val CloudWhite = Color(0xFFFFFFFF)      // Pure white for better contrast
        val StoneGray = Color(0xFFE0E0E0)       // Lighter gray
        val DeepNavy = Color(0xFF0D1B2A)        // Darker navy for better contrast
        val LavenderMist = Color(0xFF9B8FD9)    // More saturated lavender
        val SageGreen = Color(0xFF81C995)       // More vibrant sage
        
        // Dark Theme Colors
        val DarkBackground = Color(0xFF121212)   // Material dark background
        val DarkSurface = Color(0xFF1E1E1E)      // Elevated surface
        val DarkSurfaceVariant = Color(0xFF2C2C2C) // Card background
        val LightText = Color(0xFFE8E8E8)        // Light text for dark theme
        val DimText = Color(0xFFB0B0B0)          // Secondary text for dark theme
        
        // Extended Palette for States
        val CloudWhite90 = Color(0xE6F8F9FA) // 90% opacity
        val CloudWhite80 = Color(0xCCF8F9FA) // 80% opacity
        
        val StoneGray90 = Color(0xE6DADCE0)
        val StoneGray70 = Color(0xB3DADCE0)
        val StoneGray50 = Color(0x80DADCE0)
        val StoneGray30 = Color(0x4DDADCE0)
        val StoneGray10 = Color(0x1ADADCE0)
        
        val DeepNavy90 = Color(0xE61C2833)
        val DeepNavy80 = Color(0xCC1C2833)
        val DeepNavy70 = Color(0xB31C2833)
        val DeepNavy50 = Color(0x801C2833)
        val DeepNavy30 = Color(0x4D1C2833)
        val DeepNavy10 = Color(0x1A1C2833)
        
        val LavenderMist90 = Color(0xE6C8C5E1)
        val LavenderMist70 = Color(0xB3C8C5E1)
        val LavenderMist50 = Color(0x80C8C5E1)
        val LavenderMist30 = Color(0x4DC8C5E1)
        val LavenderMist10 = Color(0x1AC8C5E1)
        
        val SageGreen90 = Color(0xE6A9D4B2)
        val SageGreen70 = Color(0xB3A9D4B2)
        val SageGreen50 = Color(0x80A9D4B2)
        val SageGreen30 = Color(0x4DA9D4B2)
        val SageGreen10 = Color(0x1AA9D4B2)
        
        // Functional Colors
        val White = Color(0xFFFFFFFF)
        val Black = Color(0xFF000000)
        val Transparent = Color(0x00000000)
        
        // Status Colors
        val Success = Color(0xFF7BC67E)
        val Warning = Color(0xFFF4C542)
        val Error = Color(0xFFE57373)
        val Info = Color(0xFF64B5F6)
    }
    
    // ============================================
    // SPACING PRIMITIVES (4pt base unit)
    // ============================================
    
    object Spacing {
        val None: Dp = 0.dp
        val XXS: Dp = 4.dp      // 1 unit
        val XS: Dp = 8.dp       // 2 units
        val SM: Dp = 12.dp      // 3 units
        val MD: Dp = 16.dp      // 4 units
        val LG: Dp = 24.dp      // 6 units
        val XL: Dp = 32.dp      // 8 units
        val XXL: Dp = 40.dp     // 10 units
        val XXXL: Dp = 48.dp    // 12 units
        val Huge: Dp = 64.dp    // 16 units
        val Massive: Dp = 80.dp // 20 units
    }
    
    // ============================================
    // BORDER RADIUS PRIMITIVES
    // ============================================
    
    object BorderRadius {
        val None: Dp = 0.dp
        val XS: Dp = 4.dp
        val SM: Dp = 8.dp
        val MD: Dp = 12.dp
        val LG: Dp = 16.dp      // Signature paper card radius
        val XL: Dp = 20.dp
        val XXL: Dp = 24.dp
        val Round: Dp = 999.dp  // Fully rounded
    }
    
    // ============================================
    // ELEVATION PRIMITIVES
    // ============================================
    
    object Elevation {
        val None: Dp = 0.dp
        val Level1: Dp = 1.dp   // Subtle lift
        val Level2: Dp = 2.dp   // Card elevation
        val Level3: Dp = 4.dp   // Raised elements
        val Level4: Dp = 8.dp   // Modal/Dialog
        val Level5: Dp = 16.dp  // Floating action button
    }
    
    // ============================================
    // OPACITY PRIMITIVES
    // ============================================
    
    object Opacity {
        const val Invisible = 0f
        const val Subtle = 0.03f     // Shadow opacity
        const val Faint = 0.10f
        const val Light = 0.30f
        const val Medium = 0.50f
        const val Strong = 0.70f
        const val Heavy = 0.80f
        const val VeryHeavy = 0.90f
        const val Opaque = 1f
    }
    
    // ============================================
    // BORDER WIDTH PRIMITIVES
    // ============================================
    
    object BorderWidth {
        val None: Dp = 0.dp
        val Thin: Dp = 1.dp
        val Medium: Dp = 2.dp
        val Thick: Dp = 3.dp
        val ExtraThick: Dp = 4.dp
    }
    
    // ============================================
    // ICON SIZE PRIMITIVES
    // ============================================
    
    object IconSize {
        val XS: Dp = 16.dp
        val SM: Dp = 20.dp
        val MD: Dp = 24.dp
        val LG: Dp = 32.dp
        val XL: Dp = 40.dp
        val XXL: Dp = 48.dp
        val Huge: Dp = 64.dp
    }
    
    // ============================================
    // DURATION PRIMITIVES (milliseconds)
    // ============================================
    
    object Duration {
        const val Instant = 0
        const val Quick = 100
        const val Fast = 150        // Signature transition
        const val Normal = 200
        const val Moderate = 300
        const val Slow = 400
        const val VerySlow = 500
        const val Leisurely = 700
    }
}
