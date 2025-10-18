package com.yupi.read.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.yupi.read.ui.theme.tokens.SemanticTokens

/**
 * YupiTextField - Production-grade text input component
 * 
 * Features:
 * - Smooth focus transitions
 * - Error states with validation
 * - Helper text support
 * - Leading/trailing icons
 * - Accessibility support
 */

@Composable
fun YupiTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    textStyle: TextStyle = MaterialTheme.typography.bodyLarge,
    label: String? = null,
    placeholder: String? = null,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    supportingText: String? = null,
    isError: Boolean = false,
    errorMessage: String? = null,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    singleLine: Boolean = true,
    maxLines: Int = if (singleLine) 1 else Int.MAX_VALUE,
    minLines: Int = 1,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
    contentDescription: String? = null
) {
    val isFocused by interactionSource.collectIsFocusedAsState()
    
    val borderColor by animateColorAsState(
        targetValue = when {
            isError -> SemanticTokens.Colors.borderError
            isFocused -> SemanticTokens.Colors.borderFocus
            else -> SemanticTokens.Colors.borderPrimary
        },
        label = "TextFieldBorderColor"
    )
    
    Column(
        modifier = modifier.semantics {
            contentDescription?.let { this.contentDescription = it }
        }
    ) {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            enabled = enabled,
            readOnly = readOnly,
            textStyle = textStyle,
            label = label?.let { { Text(it) } },
            placeholder = placeholder?.let { { Text(it) } },
            leadingIcon = leadingIcon,
            trailingIcon = trailingIcon,
            supportingText = if (isError && errorMessage != null) {
                { Text(errorMessage) }
            } else if (supportingText != null) {
                { Text(supportingText) }
            } else null,
            isError = isError,
            visualTransformation = visualTransformation,
            keyboardOptions = keyboardOptions,
            keyboardActions = keyboardActions,
            singleLine = singleLine,
            maxLines = maxLines,
            minLines = minLines,
            interactionSource = interactionSource,
            shape = MaterialTheme.shapes.medium,
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = SemanticTokens.Colors.surfacePrimary,
                unfocusedContainerColor = SemanticTokens.Colors.surfacePrimary,
                disabledContainerColor = SemanticTokens.Colors.surfaceDisabled,
                errorContainerColor = SemanticTokens.Colors.surfacePrimary,
                
                focusedBorderColor = borderColor,
                unfocusedBorderColor = borderColor,
                disabledBorderColor = SemanticTokens.Colors.borderSubtle,
                errorBorderColor = SemanticTokens.Colors.borderError,
                
                focusedTextColor = SemanticTokens.Colors.textPrimary,
                unfocusedTextColor = SemanticTokens.Colors.textPrimary,
                disabledTextColor = SemanticTokens.Colors.textDisabled,
                errorTextColor = SemanticTokens.Colors.textPrimary,
                
                focusedLabelColor = SemanticTokens.Colors.accentPrimary,
                unfocusedLabelColor = SemanticTokens.Colors.textSecondary,
                disabledLabelColor = SemanticTokens.Colors.textDisabled,
                errorLabelColor = SemanticTokens.Colors.statusError,
                
                focusedPlaceholderColor = SemanticTokens.Colors.textTertiary,
                unfocusedPlaceholderColor = SemanticTokens.Colors.textTertiary,
                disabledPlaceholderColor = SemanticTokens.Colors.textDisabled,
                errorPlaceholderColor = SemanticTokens.Colors.textTertiary,
                
                focusedSupportingTextColor = SemanticTokens.Colors.textSecondary,
                unfocusedSupportingTextColor = SemanticTokens.Colors.textSecondary,
                disabledSupportingTextColor = SemanticTokens.Colors.textDisabled,
                errorSupportingTextColor = SemanticTokens.Colors.statusError,
                
                focusedLeadingIconColor = SemanticTokens.Colors.accentPrimary,
                unfocusedLeadingIconColor = SemanticTokens.Colors.textSecondary,
                disabledLeadingIconColor = SemanticTokens.Colors.textDisabled,
                errorLeadingIconColor = SemanticTokens.Colors.statusError,
                
                focusedTrailingIconColor = SemanticTokens.Colors.accentPrimary,
                unfocusedTrailingIconColor = SemanticTokens.Colors.textSecondary,
                disabledTrailingIconColor = SemanticTokens.Colors.textDisabled,
                errorTrailingIconColor = SemanticTokens.Colors.statusError
            )
        )
    }
}

/**
 * Search field variant with search icon
 */
@Composable
fun YupiSearchField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "Search...",
    onSearch: () -> Unit = {},
    enabled: Boolean = true
) {
    YupiTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier,
        enabled = enabled,
        placeholder = placeholder,
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Search",
                tint = SemanticTokens.Colors.textSecondary
            )
        },
        trailingIcon = if (value.isNotEmpty()) {
            {
                YupiIconButton(
                    onClick = { onValueChange("") },
                    contentDescription = "Clear search"
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = null
                    )
                }
            }
        } else null,
        singleLine = true,
        keyboardOptions = KeyboardOptions(
            imeAction = androidx.compose.ui.text.input.ImeAction.Search
        ),
        keyboardActions = KeyboardActions(
            onSearch = { onSearch() }
        )
    )
}
