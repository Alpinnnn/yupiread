package com.yupi.read.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.progressSemantics
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.yupi.read.ui.theme.YupiMotion
import com.yupi.read.ui.theme.YupiTextStyles
import com.yupi.read.ui.theme.tokens.SemanticTokens
import kotlin.math.min

/**
 * YupiProgressIndicator - Smooth progress visualization
 * 
 * Features:
 * - Smooth progress updates (400ms)
 * - Reading-time counter integration
 * - Circular and linear variants
 * - Accessibility support
 */

/**
 * Circular progress indicator with smooth animation
 * Perfect for reading time tracking
 */
@Composable
fun YupiCircularProgress(
    progress: Float,
    modifier: Modifier = Modifier,
    size: Dp = 120.dp,
    strokeWidth: Dp = 8.dp,
    backgroundColor: Color = SemanticTokens.Colors.borderSubtle,
    progressColor: Color = SemanticTokens.Colors.accentPrimary,
    showPercentage: Boolean = true,
    centerContent: @Composable (BoxScope.() -> Unit)? = null
) {
    val animatedProgress by animateFloatAsState(
        targetValue = progress.coerceIn(0f, 1f),
        animationSpec = tween(
            durationMillis = SemanticTokens.Duration.progressUpdate,
            easing = YupiMotion.DeceleratedEasing
        ),
        label = "CircularProgress"
    )
    
    Box(
        modifier = modifier
            .size(size)
            .progressSemantics(progress),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val canvasSize = this.size.minDimension
            val radius = (canvasSize - strokeWidth.toPx()) / 2
            val center = Offset(this.size.width / 2, this.size.height / 2)
            
            // Background circle
            drawCircle(
                color = backgroundColor,
                radius = radius,
                center = center,
                style = Stroke(width = strokeWidth.toPx())
            )
            
            // Progress arc
            val sweepAngle = 360f * animatedProgress
            drawArc(
                color = progressColor,
                startAngle = -90f,
                sweepAngle = sweepAngle,
                useCenter = false,
                topLeft = Offset(
                    center.x - radius,
                    center.y - radius
                ),
                size = Size(radius * 2, radius * 2),
                style = Stroke(
                    width = strokeWidth.toPx(),
                    cap = StrokeCap.Round
                )
            )
        }
        
        if (centerContent != null) {
            centerContent()
        } else if (showPercentage) {
            Text(
                text = "${(animatedProgress * 100).toInt()}%",
                style = YupiTextStyles.statNumber.copy(
                    fontSize = YupiTextStyles.statNumber.fontSize * (size.value / 120f)
                ),
                color = SemanticTokens.Colors.textPrimary
            )
        }
    }
}

/**
 * Reading time progress with counter
 */
@Composable
fun YupiReadingProgress(
    currentMinutes: Int,
    totalMinutes: Int,
    modifier: Modifier = Modifier,
    size: Dp = 120.dp
) {
    val progress = if (totalMinutes > 0) {
        (currentMinutes.toFloat() / totalMinutes.toFloat()).coerceIn(0f, 1f)
    } else 0f
    
    val animatedMinutes by animateIntAsState(
        targetValue = currentMinutes,
        animationSpec = tween(
            durationMillis = SemanticTokens.Duration.progressUpdate,
            easing = YupiMotion.DeceleratedEasing
        ),
        label = "ReadingMinutes"
    )
    
    YupiCircularProgress(
        progress = progress,
        modifier = modifier,
        size = size,
        showPercentage = false,
        progressColor = SemanticTokens.Colors.accentSecondary
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "$animatedMinutes",
                style = YupiTextStyles.statNumber.copy(
                    fontSize = YupiTextStyles.statNumber.fontSize * (size.value / 120f)
                ),
                color = SemanticTokens.Colors.textPrimary
            )
            Text(
                text = "min",
                style = YupiTextStyles.statLabel.copy(
                    fontSize = YupiTextStyles.statLabel.fontSize * (size.value / 120f)
                ),
                color = SemanticTokens.Colors.textSecondary
            )
        }
    }
}

/**
 * Linear progress indicator with smooth animation
 */
@Composable
fun YupiLinearProgress(
    progress: Float,
    modifier: Modifier = Modifier,
    height: Dp = 4.dp,
    backgroundColor: Color = SemanticTokens.Colors.borderSubtle,
    progressColor: Color = SemanticTokens.Colors.accentPrimary,
    rounded: Boolean = true
) {
    val animatedProgress by animateFloatAsState(
        targetValue = progress.coerceIn(0f, 1f),
        animationSpec = tween(
            durationMillis = SemanticTokens.Duration.progressUpdate,
            easing = YupiMotion.DeceleratedEasing
        ),
        label = "LinearProgress"
    )
    
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .progressSemantics(progress)
    ) {
        val strokeCap = if (rounded) StrokeCap.Round else StrokeCap.Butt
        val yOffset = this.size.height / 2
        
        // Background line
        drawLine(
            color = backgroundColor,
            start = Offset(0f, yOffset),
            end = Offset(this.size.width, yOffset),
            strokeWidth = this.size.height,
            cap = strokeCap
        )
        
        // Progress line
        val progressWidth = this.size.width * animatedProgress
        if (progressWidth > 0) {
            drawLine(
                color = progressColor,
                start = Offset(0f, yOffset),
                end = Offset(progressWidth, yOffset),
                strokeWidth = this.size.height,
                cap = strokeCap
            )
        }
    }
}

/**
 * Indeterminate loading indicator
 */
@Composable
fun YupiLoadingIndicator(
    modifier: Modifier = Modifier,
    size: Dp = 40.dp,
    color: Color = SemanticTokens.Colors.accentPrimary
) {
    val infiniteTransition = rememberInfiniteTransition(label = "LoadingRotation")
    val rotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 1000,
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Restart
        ),
        label = "Rotation"
    )
    
    Canvas(
        modifier = modifier.size(size)
    ) {
        val strokeWidth = this.size.minDimension * 0.1f
        val radius = (this.size.minDimension - strokeWidth) / 2
        val center = Offset(this.size.width / 2, this.size.height / 2)
        
        drawArc(
            color = color,
            startAngle = rotation,
            sweepAngle = 270f,
            useCenter = false,
            topLeft = Offset(
                center.x - radius,
                center.y - radius
            ),
            size = Size(radius * 2, radius * 2),
            style = Stroke(
                width = strokeWidth,
                cap = StrokeCap.Round
            )
        )
    }
}

/**
 * Skeleton loading placeholder
 */
@Composable
fun YupiSkeleton(
    modifier: Modifier = Modifier,
    baseColor: Color = SemanticTokens.Colors.borderSubtle,
    highlightColor: Color = SemanticTokens.Colors.surfaceSecondary
) {
    val infiniteTransition = rememberInfiniteTransition(label = "SkeletonShimmer")
    val alpha by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue = 0.9f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 1000,
                easing = FastOutSlowInEasing
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = "SkeletonAlpha"
    )
    
    Box(
        modifier = modifier.fillMaxWidth()
    ) {
        Canvas(modifier = Modifier.matchParentSize()) {
            drawRect(
                color = baseColor.copy(alpha = alpha)
            )
        }
    }
}
