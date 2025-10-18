package com.yupi.read.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.yupi.read.R
import com.yupi.read.ui.theme.tokens.PrimitiveTokens

/**
 * Typography System
 * Display: SF Pro Rounded Semibold - Custom font
 * Body: Work Sans Variable - Custom font
 * 
 * Rules:
 * H1: 30pt / Bold / Navy
 * H2: 22pt / Semibold / Navy 80%
 * Body: 17pt / Regular / Navy 70%
 * Caption: 14pt / Light / Lavender
 */

// Custom fonts
private val SFProRounded = FontFamily(
    Font(R.font.sf_pro_rounded_semibold, FontWeight.SemiBold),
    Font(R.font.sf_pro_rounded_semibold, FontWeight.Bold)
)

private val WorkSans = FontFamily(
    Font(R.font.work_sans_variable, FontWeight.Light),
    Font(R.font.work_sans_variable, FontWeight.Normal),
    Font(R.font.work_sans_variable, FontWeight.Medium),
    Font(R.font.work_sans_variable, FontWeight.SemiBold)
)

val YupiTypography = Typography(
    // Display styles (SF Pro Rounded)
    displayLarge = TextStyle(
        fontFamily = SFProRounded,
        fontWeight = FontWeight.Bold,
        fontSize = 34.sp,
        lineHeight = 42.sp,
        letterSpacing = 0.sp,
        color = PrimitiveTokens.Colors.DeepNavy
    ),
    displayMedium = TextStyle(
        fontFamily = SFProRounded,
        fontWeight = FontWeight.Bold,
        fontSize = 30.sp, // H1
        lineHeight = 38.sp,
        letterSpacing = 0.sp,
        color = PrimitiveTokens.Colors.DeepNavy
    ),
    displaySmall = TextStyle(
        fontFamily = SFProRounded,
        fontWeight = FontWeight.SemiBold,
        fontSize = 26.sp,
        lineHeight = 34.sp,
        letterSpacing = 0.sp,
        color = PrimitiveTokens.Colors.DeepNavy
    ),
    
    // Headline styles
    headlineLarge = TextStyle(
        fontFamily = SFProRounded,
        fontWeight = FontWeight.SemiBold,
        fontSize = 24.sp,
        lineHeight = 32.sp,
        letterSpacing = 0.sp,
        color = PrimitiveTokens.Colors.DeepNavy
    ),
    headlineMedium = TextStyle(
        fontFamily = SFProRounded,
        fontWeight = FontWeight.SemiBold,
        fontSize = 22.sp, // H2
        lineHeight = 30.sp,
        letterSpacing = 0.sp,
        color = PrimitiveTokens.Colors.DeepNavy80
    ),
    headlineSmall = TextStyle(
        fontFamily = SFProRounded,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp,
        color = PrimitiveTokens.Colors.DeepNavy80
    ),
    
    // Title styles
    titleLarge = TextStyle(
        fontFamily = WorkSans,
        fontWeight = FontWeight.Medium,
        fontSize = 19.sp,
        lineHeight = 26.sp,
        letterSpacing = 0.sp,
        color = PrimitiveTokens.Colors.DeepNavy
    ),
    titleMedium = TextStyle(
        fontFamily = WorkSans,
        fontWeight = FontWeight.Medium,
        fontSize = 18.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.15.sp,
        color = PrimitiveTokens.Colors.DeepNavy
    ),
    titleSmall = TextStyle(
        fontFamily = WorkSans,
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 22.sp,
        letterSpacing = 0.1.sp,
        color = PrimitiveTokens.Colors.DeepNavy
    ),
    
    // Body styles (Work Sans)
    bodyLarge = TextStyle(
        fontFamily = WorkSans,
        fontWeight = FontWeight.Normal,
        fontSize = 17.sp, // Body
        lineHeight = 26.sp,
        letterSpacing = 0.5.sp,
        color = PrimitiveTokens.Colors.DeepNavy70
    ),
    bodyMedium = TextStyle(
        fontFamily = WorkSans,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = 22.sp,
        letterSpacing = 0.25.sp,
        color = PrimitiveTokens.Colors.DeepNavy70
    ),
    bodySmall = TextStyle(
        fontFamily = WorkSans,
        fontWeight = FontWeight.Normal,
        fontSize = 13.sp,
        lineHeight = 18.sp,
        letterSpacing = 0.4.sp,
        color = PrimitiveTokens.Colors.DeepNavy70
    ),
    
    // Label styles
    labelLarge = TextStyle(
        fontFamily = WorkSans,
        fontWeight = FontWeight.Medium,
        fontSize = 15.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.1.sp,
        color = PrimitiveTokens.Colors.DeepNavy
    ),
    labelMedium = TextStyle(
        fontFamily = WorkSans,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp, // Caption
        lineHeight = 18.sp,
        letterSpacing = 0.5.sp,
        color = PrimitiveTokens.Colors.LavenderMist
    ),
    labelSmall = TextStyle(
        fontFamily = WorkSans,
        fontWeight = FontWeight.Light,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp,
        color = PrimitiveTokens.Colors.LavenderMist
    )
)

// Custom typography extensions for specific use cases
object YupiTextStyles {
    val statNumber = TextStyle(
        fontFamily = SFProRounded,
        fontWeight = FontWeight.Bold,
        fontSize = 32.sp,
        lineHeight = 40.sp,
        letterSpacing = 0.sp,
        color = PrimitiveTokens.Colors.DeepNavy
    )
    
    val statLabel = TextStyle(
        fontFamily = WorkSans,
        fontWeight = FontWeight.Normal,
        fontSize = 13.sp,
        lineHeight = 18.sp,
        letterSpacing = 0.5.sp,
        color = PrimitiveTokens.Colors.DeepNavy70
    )
    
    val cardTitle = TextStyle(
        fontFamily = SFProRounded,
        fontWeight = FontWeight.SemiBold,
        fontSize = 18.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.sp,
        color = PrimitiveTokens.Colors.DeepNavy
    )
    
    val cardSubtitle = TextStyle(
        fontFamily = WorkSans,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.25.sp,
        color = PrimitiveTokens.Colors.DeepNavy70
    )
    
    val buttonText = TextStyle(
        fontFamily = WorkSans,
        fontWeight = FontWeight.Medium,
        fontSize = 15.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.5.sp,
        color = PrimitiveTokens.Colors.DeepNavy
    )
    
    val navigationLabel = TextStyle(
        fontFamily = WorkSans,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp,
        color = PrimitiveTokens.Colors.DeepNavy70
    )
}
