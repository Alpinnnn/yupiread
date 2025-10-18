package com.yupi.read.ui.theme

import androidx.compose.animation.core.*
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.ui.graphics.TransformOrigin
import com.yupi.read.ui.theme.tokens.SemanticTokens

/**
 * Motion Choreography System
 * Slow fade + scale-in (150ms) transitions
 * Reading-time counter smoothly increases as progress circle fills
 * Navigation transitions are cross-dissolves
 * No abrupt movement — everything flows
 */

object YupiMotion {
    
    // ============================================
    // EASING CURVES
    // ============================================
    
    /**
     * Standard easing - Most common, natural deceleration
     * Used for: General UI transitions, cards appearing
     */
    val StandardEasing = CubicBezierEasing(0.4f, 0.0f, 0.2f, 1.0f)
    
    /**
     * Emphasized easing - More pronounced, elegant
     * Used for: Important state changes, navigation
     */
    val EmphasizedEasing = CubicBezierEasing(0.2f, 0.0f, 0.0f, 1.0f)
    
    /**
     * Decelerated easing - Smooth entrance
     * Used for: Elements entering the screen
     */
    val DeceleratedEasing = CubicBezierEasing(0.0f, 0.0f, 0.2f, 1.0f)
    
    /**
     * Accelerated easing - Quick exit
     * Used for: Elements leaving the screen
     */
    val AcceleratedEasing = CubicBezierEasing(0.4f, 0.0f, 1.0f, 1.0f)
    
    /**
     * Linear easing - Constant speed
     * Used for: Progress indicators, loading states
     */
    val LinearEasing = androidx.compose.animation.core.LinearEasing
    
    // ============================================
    // ANIMATION SPECS
    // ============================================
    
    /**
     * Signature fade + scale animation (150ms)
     */
    fun <T> fadeScaleSpec(): FiniteAnimationSpec<T> = tween(
        durationMillis = SemanticTokens.Duration.fadeIn,
        easing = StandardEasing
    )
    
    /**
     * Cross-dissolve for navigation (300ms)
     */
    fun <T> crossDissolveSpec(): FiniteAnimationSpec<T> = tween(
        durationMillis = SemanticTokens.Duration.crossDissolve,
        easing = EmphasizedEasing
    )
    
    /**
     * Smooth progress update (400ms)
     */
    fun progressSpec(): AnimationSpec<Float> = tween(
        durationMillis = SemanticTokens.Duration.progressUpdate,
        easing = DeceleratedEasing
    )
    
    /**
     * Smooth progress update for Int values (400ms)
     */
    fun progressSpecInt(): AnimationSpec<Int> = tween(
        durationMillis = SemanticTokens.Duration.progressUpdate,
        easing = DeceleratedEasing
    )
    
    /**
     * Quick interaction feedback (150ms)
     */
    fun <T> interactionSpec(): FiniteAnimationSpec<T> = tween(
        durationMillis = SemanticTokens.Duration.fadeIn,
        easing = StandardEasing
    )
    
    /**
     * Slide animation (200ms)
     */
    fun <T> slideSpec(): FiniteAnimationSpec<T> = tween(
        durationMillis = SemanticTokens.Duration.slideIn,
        easing = DeceleratedEasing
    )
    
    /**
     * Spring animation for natural movement
     */
    fun <T> springSpec(
        dampingRatio: Float = Spring.DampingRatioMediumBouncy,
        stiffness: Float = Spring.StiffnessMedium
    ): SpringSpec<T> = spring(
        dampingRatio = dampingRatio,
        stiffness = stiffness
    )
    
    // ============================================
    // ENTER TRANSITIONS
    // ============================================
    
    /**
     * Signature fade + scale in
     */
    fun fadeScaleIn(
        initialScale: Float = 0.92f,
        transformOrigin: TransformOrigin = TransformOrigin.Center
    ) = fadeIn(
        animationSpec = fadeScaleSpec()
    ) + scaleIn(
        initialScale = initialScale,
        transformOrigin = transformOrigin,
        animationSpec = fadeScaleSpec()
    )
    
    /**
     * Cross-dissolve fade in
     */
    fun crossFadeIn() = fadeIn(
        animationSpec = crossDissolveSpec()
    )
    
    /**
     * Slide in from right (navigation forward)
     */
    fun slideInFromRight() = slideInHorizontally(
        initialOffsetX = { it },
        animationSpec = slideSpec()
    ) + fadeIn(
        animationSpec = slideSpec()
    )
    
    /**
     * Slide in from left (navigation back)
     */
    fun slideInFromLeft() = slideInHorizontally(
        initialOffsetX = { -it },
        animationSpec = slideSpec()
    ) + fadeIn(
        animationSpec = slideSpec()
    )
    
    // ============================================
    // EXIT TRANSITIONS
    // ============================================
    
    /**
     * Signature fade + scale out
     */
    fun fadeScaleOut(
        targetScale: Float = 0.92f,
        transformOrigin: TransformOrigin = TransformOrigin.Center
    ) = fadeOut(
        animationSpec = fadeScaleSpec()
    ) + scaleOut(
        targetScale = targetScale,
        transformOrigin = transformOrigin,
        animationSpec = fadeScaleSpec()
    )
    
    /**
     * Cross-dissolve fade out
     */
    fun crossFadeOut() = fadeOut(
        animationSpec = crossDissolveSpec()
    )
    
    /**
     * Slide out to left (navigation forward)
     */
    fun slideOutToLeft() = slideOutHorizontally(
        targetOffsetX = { -it },
        animationSpec = slideSpec()
    ) + fadeOut(
        animationSpec = slideSpec()
    )
    
    /**
     * Slide out to right (navigation back)
     */
    fun slideOutToRight() = slideOutHorizontally(
        targetOffsetX = { it },
        animationSpec = slideSpec()
    ) + fadeOut(
        animationSpec = slideSpec()
    )
    
    // ============================================
    // ANIMATED VISIBILITY HELPERS
    // ============================================
    
    /**
     * Default enter transition for most UI elements
     */
    val DefaultEnter = fadeScaleIn()
    
    /**
     * Default exit transition for most UI elements
     */
    val DefaultExit = fadeScaleOut()
    
    /**
     * Navigation forward transitions
     */
    val NavigationForwardEnter = slideInFromRight()
    val NavigationForwardExit = slideOutToLeft()
    
    /**
     * Navigation back transitions
     */
    val NavigationBackEnter = slideInFromLeft()
    val NavigationBackExit = slideOutToRight()
}

/**
 * Animated float state for smooth value transitions
 */
@androidx.compose.runtime.Composable
fun animateFloatAsState(
    targetValue: Float,
    label: String = "FloatAnimation"
): androidx.compose.runtime.State<Float> {
    return androidx.compose.animation.core.animateFloatAsState(
        targetValue = targetValue,
        animationSpec = YupiMotion.progressSpec(),
        label = label
    )
}

/**
 * Animated int state for counters
 */
@androidx.compose.runtime.Composable
fun animateIntAsState(
    targetValue: Int,
    label: String = "IntAnimation"
): androidx.compose.runtime.State<Int> {
    return androidx.compose.animation.core.animateIntAsState(
        targetValue = targetValue,
        animationSpec = YupiMotion.progressSpecInt(),
        label = label
    )
}
