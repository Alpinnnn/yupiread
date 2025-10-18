package com.yupi.read.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import com.yupi.read.ui.theme.YupiTextStyles
import com.yupi.read.ui.theme.tokens.SemanticTokens

/**
 * YupiButton - Production-grade button component
 * 
 * Features:
 * - Smooth transitions (150ms)
 * - All states: Default, Hover, Pressed, Disabled, Loading
 * - Accessibility support with content descriptions
 * - Icon support
 * 
 * Variants:
 * - Primary: Filled with accent color
 * - Secondary: Outlined with accent color
 * - Tertiary: Text-only minimal style
 * - Danger: For destructive actions
 */

enum class YupiButtonVariant {
    Primary,
    Secondary,
    Tertiary,
    Danger
}

enum class YupiButtonSize {
    Small,
    Medium,
    Large
}

@Composable
fun YupiButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: YupiButtonVariant = YupiButtonVariant.Primary,
    size: YupiButtonSize = YupiButtonSize.Medium,
    enabled: Boolean = true,
    loading: Boolean = false,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    contentDescription: String? = null,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
    content: @Composable RowScope.() -> Unit
) {
    val isHovered by interactionSource.collectIsHoveredAsState()
    val isPressed by interactionSource.collectIsPressedAsState()
    
    val isInteractive = enabled && !loading
    
    // Size configuration
    val (height, horizontalPadding, verticalPadding, textStyle, iconSize) = when (size) {
        YupiButtonSize.Small -> SizeConfig(
            height = 36.dp,
            horizontalPadding = SemanticTokens.Spacing.componentPaddingMedium,
            verticalPadding = SemanticTokens.Spacing.componentPaddingSmall,
            textStyle = YupiTextStyles.buttonText.copy(fontSize = YupiTextStyles.buttonText.fontSize * 0.9f),
            iconSize = SemanticTokens.IconSize.small
        )
        YupiButtonSize.Medium -> SizeConfig(
            height = 44.dp,
            horizontalPadding = SemanticTokens.Spacing.buttonPaddingHorizontal,
            verticalPadding = SemanticTokens.Spacing.buttonPaddingVertical,
            textStyle = YupiTextStyles.buttonText,
            iconSize = SemanticTokens.IconSize.medium
        )
        YupiButtonSize.Large -> SizeConfig(
            height = 52.dp,
            horizontalPadding = SemanticTokens.Spacing.componentPaddingLarge,
            verticalPadding = SemanticTokens.Spacing.componentPaddingMedium,
            textStyle = YupiTextStyles.buttonText.copy(fontSize = YupiTextStyles.buttonText.fontSize * 1.1f),
            iconSize = SemanticTokens.IconSize.large
        )
    }
    
    // Color configuration based on variant and state
    val containerColor by animateColorAsState(
        targetValue = when (variant) {
            YupiButtonVariant.Primary -> when {
                !isInteractive -> SemanticTokens.Colors.interactiveDisabled
                isPressed -> SemanticTokens.Colors.interactivePressed
                isHovered -> SemanticTokens.Colors.interactiveHover
                else -> SemanticTokens.Colors.interactivePrimary
            }
            YupiButtonVariant.Secondary -> when {
                !isInteractive -> Color.Transparent
                isPressed -> SemanticTokens.Colors.surfacePressed
                isHovered -> SemanticTokens.Colors.surfaceHover
                else -> Color.Transparent
            }
            YupiButtonVariant.Tertiary -> Color.Transparent
            YupiButtonVariant.Danger -> when {
                !isInteractive -> SemanticTokens.Colors.interactiveDisabled
                isPressed -> SemanticTokens.Colors.statusError.copy(alpha = 0.8f)
                isHovered -> SemanticTokens.Colors.statusError.copy(alpha = 0.9f)
                else -> SemanticTokens.Colors.statusError
            }
        },
        label = "ButtonContainerColor"
    )
    
    val contentColor by animateColorAsState(
        targetValue = when (variant) {
            YupiButtonVariant.Primary -> if (isInteractive) 
                SemanticTokens.Colors.textOnAccent 
            else 
                SemanticTokens.Colors.textDisabled
            YupiButtonVariant.Secondary -> if (isInteractive)
                SemanticTokens.Colors.interactivePrimary
            else
                SemanticTokens.Colors.textDisabled
            YupiButtonVariant.Tertiary -> if (isInteractive)
                SemanticTokens.Colors.textPrimary
            else
                SemanticTokens.Colors.textDisabled
            YupiButtonVariant.Danger -> if (isInteractive)
                SemanticTokens.Colors.textOnAccent
            else
                SemanticTokens.Colors.textDisabled
        },
        label = "ButtonContentColor"
    )
    
    val border = when (variant) {
        YupiButtonVariant.Secondary -> BorderStroke(
            width = SemanticTokens.BorderWidth.default,
            color = if (isInteractive) 
                SemanticTokens.Colors.interactivePrimary 
            else 
                SemanticTokens.Colors.borderSubtle
        )
        else -> null
    }
    
    val elevation by animateDpAsState(
        targetValue = when {
            !isInteractive -> 0.dp
            isPressed -> 0.dp
            isHovered && variant == YupiButtonVariant.Primary -> 2.dp
            else -> 0.dp
        },
        label = "ButtonElevation"
    )
    
    Button(
        onClick = onClick,
        modifier = modifier
            .heightIn(min = height)
            .semantics {
                role = Role.Button
                contentDescription?.let { this.contentDescription = it }
            },
        enabled = isInteractive,
        shape = ButtonDefaults.shape,
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = contentColor,
            disabledContainerColor = containerColor,
            disabledContentColor = contentColor
        ),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = elevation,
            pressedElevation = 0.dp,
            hoveredElevation = elevation,
            disabledElevation = 0.dp
        ),
        border = border,
        contentPadding = PaddingValues(
            horizontal = horizontalPadding,
            vertical = verticalPadding
        ),
        interactionSource = interactionSource
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.buttonGap),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (loading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(iconSize),
                    strokeWidth = 2.dp,
                    color = contentColor
                )
            } else {
                leadingIcon?.let {
                    Box(modifier = Modifier.size(iconSize)) {
                        it()
                    }
                }
            }
            
            ProvideTextStyle(value = textStyle) {
                content()
            }
            
            if (!loading) {
                trailingIcon?.let {
                    Box(modifier = Modifier.size(iconSize)) {
                        it()
                    }
                }
            }
        }
    }
}

private data class SizeConfig(
    val height: androidx.compose.ui.unit.Dp,
    val horizontalPadding: androidx.compose.ui.unit.Dp,
    val verticalPadding: androidx.compose.ui.unit.Dp,
    val textStyle: TextStyle,
    val iconSize: androidx.compose.ui.unit.Dp
)

/**
 * Icon button variant
 */
@Composable
fun YupiIconButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    variant: YupiButtonVariant = YupiButtonVariant.Tertiary,
    contentDescription: String? = null,
    icon: @Composable () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isHovered by interactionSource.collectIsHoveredAsState()
    val isPressed by interactionSource.collectIsPressedAsState()
    
    val backgroundColor by animateColorAsState(
        targetValue = when {
            !enabled -> Color.Transparent
            isPressed -> SemanticTokens.Colors.surfacePressed
            isHovered -> SemanticTokens.Colors.surfaceHover
            else -> Color.Transparent
        },
        label = "IconButtonBackground"
    )
    
    val contentColor by animateColorAsState(
        targetValue = when (variant) {
            YupiButtonVariant.Primary -> if (enabled) 
                SemanticTokens.Colors.interactivePrimary 
            else 
                SemanticTokens.Colors.textDisabled
            YupiButtonVariant.Danger -> if (enabled)
                SemanticTokens.Colors.statusError
            else
                SemanticTokens.Colors.textDisabled
            else -> if (enabled)
                SemanticTokens.Colors.textPrimary
            else
                SemanticTokens.Colors.textDisabled
        },
        label = "IconButtonContent"
    )
    
    IconButton(
        onClick = onClick,
        modifier = modifier.semantics {
            contentDescription?.let { this.contentDescription = it }
        },
        enabled = enabled,
        colors = IconButtonDefaults.iconButtonColors(
            containerColor = backgroundColor,
            contentColor = contentColor,
            disabledContainerColor = backgroundColor,
            disabledContentColor = contentColor
        ),
        interactionSource = interactionSource
    ) {
        icon()
    }
}
