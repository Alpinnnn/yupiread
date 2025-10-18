package com.yupi.read.ui.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.yupi.read.ui.theme.tokens.SemanticTokens

/**
 * YupiCard - Signature floating paper texture component
 * 
 * Features:
 * - Soft shadow rgba(0,0,0,0.03)
 * - Rounded corners (16px radius)
 * - Smooth elevation changes on interaction
 * - All states: Default, Hover, Pressed, Disabled
 * - Accessibility support
 * 
 * Variants:
 * - Standard: White surface with subtle shadow
 * - Elevated: Higher elevation for emphasis
 * - Outlined: Border instead of shadow
 * - Filled: Colored background
 */

enum class YupiCardVariant {
    Standard,
    Elevated,
    Outlined,
    Filled
}

enum class YupiCardState {
    Default,
    Hover,
    Pressed,
    Disabled
}

@Composable
fun YupiCard(
    onClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
    variant: YupiCardVariant = YupiCardVariant.Standard,
    enabled: Boolean = true,
    shape: Shape = CardDefaults.shape,
    containerColor: Color = SemanticTokens.Colors.surfacePrimary,
    contentColor: Color = SemanticTokens.Colors.textPrimary,
    border: BorderStroke? = null,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
    content: @Composable ColumnScope.() -> Unit
) {
    val isHovered by interactionSource.collectIsHoveredAsState()
    val isPressed by interactionSource.collectIsPressedAsState()
    
    val currentState = when {
        !enabled -> YupiCardState.Disabled
        isPressed -> YupiCardState.Pressed
        isHovered -> YupiCardState.Hover
        else -> YupiCardState.Default
    }
    
    // Animated elevation based on state
    val elevation by animateDpAsState(
        targetValue = when (variant) {
            YupiCardVariant.Standard -> when (currentState) {
                YupiCardState.Default -> SemanticTokens.Elevation.card
                YupiCardState.Hover -> SemanticTokens.Elevation.cardHover
                YupiCardState.Pressed -> SemanticTokens.Elevation.card
                YupiCardState.Disabled -> SemanticTokens.Elevation.card
            }
            YupiCardVariant.Elevated -> when (currentState) {
                YupiCardState.Default -> SemanticTokens.Elevation.cardHover
                YupiCardState.Hover -> SemanticTokens.Elevation.dialog
                YupiCardState.Pressed -> SemanticTokens.Elevation.cardHover
                YupiCardState.Disabled -> SemanticTokens.Elevation.cardHover
            }
            YupiCardVariant.Outlined -> 0.dp
            YupiCardVariant.Filled -> SemanticTokens.Elevation.card
        },
        label = "CardElevation"
    )
    
    val finalContainerColor = when {
        !enabled -> SemanticTokens.Colors.surfaceDisabled
        variant == YupiCardVariant.Filled -> containerColor
        currentState == YupiCardState.Hover -> SemanticTokens.Colors.surfaceHover
        currentState == YupiCardState.Pressed -> SemanticTokens.Colors.surfacePressed
        else -> containerColor
    }
    
    val finalBorder = when (variant) {
        YupiCardVariant.Outlined -> border ?: BorderStroke(
            width = SemanticTokens.BorderWidth.default,
            color = if (enabled) SemanticTokens.Colors.borderPrimary 
                   else SemanticTokens.Colors.borderSubtle
        )
        else -> border
    }
    
    val cardModifier = modifier
        .shadow(
            elevation = elevation,
            shape = shape,
            ambientColor = SemanticTokens.Colors.shadowSubtle,
            spotColor = SemanticTokens.Colors.shadowSubtle
        )
        .semantics {
            if (onClick != null) {
                role = Role.Button
            }
        }
    
    if (onClick != null) {
        Card(
            onClick = onClick,
            modifier = cardModifier,
            enabled = enabled,
            shape = shape,
            colors = CardDefaults.cardColors(
                containerColor = finalContainerColor,
                contentColor = contentColor,
                disabledContainerColor = SemanticTokens.Colors.surfaceDisabled,
                disabledContentColor = SemanticTokens.Colors.textDisabled
            ),
            border = finalBorder,
            interactionSource = interactionSource
        ) {
            Column(
                modifier = Modifier.padding(SemanticTokens.Spacing.cardPadding),
                verticalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.cardGap),
                content = content
            )
        }
    } else {
        Surface(
            modifier = cardModifier,
            shape = shape,
            color = finalContainerColor,
            contentColor = contentColor,
            border = finalBorder
        ) {
            Column(
                modifier = Modifier.padding(SemanticTokens.Spacing.cardPadding),
                verticalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.cardGap),
                content = content
            )
        }
    }
}

/**
 * Compact card variant with less padding
 */
@Composable
fun YupiCompactCard(
    onClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
    variant: YupiCardVariant = YupiCardVariant.Standard,
    enabled: Boolean = true,
    content: @Composable ColumnScope.() -> Unit
) {
    YupiCard(
        onClick = onClick,
        modifier = modifier,
        variant = variant,
        enabled = enabled,
        content = {
            Column(
                modifier = Modifier.padding(SemanticTokens.Spacing.componentPaddingMedium),
                verticalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.componentGap),
                content = content
            )
        }
    )
}

/**
 * Photo card with image aspect ratio
 */
@Composable
fun YupiPhotoCard(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    content: @Composable BoxScope.() -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isHovered by interactionSource.collectIsHoveredAsState()
    val isPressed by interactionSource.collectIsPressedAsState()
    
    val elevation by animateDpAsState(
        targetValue = when {
            !enabled -> SemanticTokens.Elevation.card
            isPressed -> SemanticTokens.Elevation.card
            isHovered -> SemanticTokens.Elevation.cardHover
            else -> SemanticTokens.Elevation.card
        },
        label = "PhotoCardElevation"
    )
    
    Card(
        onClick = onClick,
        modifier = modifier
            .shadow(
                elevation = elevation,
                shape = CardDefaults.shape,
                ambientColor = SemanticTokens.Colors.shadowSubtle,
                spotColor = SemanticTokens.Colors.shadowSubtle
            ),
        enabled = enabled,
        shape = CardDefaults.shape,
        colors = CardDefaults.cardColors(
            containerColor = SemanticTokens.Colors.surfacePrimary,
            contentColor = SemanticTokens.Colors.textPrimary
        ),
        interactionSource = interactionSource
    ) {
        Box(content = content)
    }
}
